package be.enterpriseapps.ngoapp.controller;

import be.enterpriseapps.ngoapp.dto.ContactForm;
import be.enterpriseapps.ngoapp.dto.EventForm;
import be.enterpriseapps.ngoapp.model.Event;
import be.enterpriseapps.ngoapp.model.Location;
import be.enterpriseapps.ngoapp.repository.EventRepository;
import be.enterpriseapps.ngoapp.repository.LocationRepository;
import jakarta.validation.Valid;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
public class WebController {

    private final EventRepository eventRepository;
    private final LocationRepository locationRepository;
    private final JavaMailSender mailSender;

    public WebController(EventRepository eventRepository, LocationRepository locationRepository, JavaMailSender mailSender) {
        this.eventRepository = eventRepository;
        this.locationRepository = locationRepository;
        this.mailSender = mailSender;
    }

    @GetMapping("/")
    public String showIndex(Model model) {
        model.addAttribute("events", eventRepository.findTop10ByOrderByIdDesc());
        return "index";
    }

    @GetMapping("/new")
    public String showEventForm(Model model) {
        model.addAttribute("eventForm", new EventForm());
        model.addAttribute("locations", locationRepository.findAll());
        return "new";
    }

    @PostMapping("/new")
    public String processEventForm(@Valid @ModelAttribute("eventForm") EventForm form, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("locations", locationRepository.findAll());
            return "new";
        }

        Location location = locationRepository.findById(form.getLocatieId()).orElse(null);
        if (location != null) {
            Event newEvent = new Event(
                    form.getTitel(),
                    form.getOmschrijving(),
                    form.getDatumTijd(),
                    form.getOrganisatie(),
                    form.getContactEmail(),
                    location
            );
            eventRepository.save(newEvent);
        }
        return "redirect:/";
    }

    @GetMapping("/details/{id}")
    public String showDetails(@PathVariable Long id, Model model) {
        Event event = eventRepository.findById(id).orElse(null);
        if (event == null) return "redirect:/";

        model.addAttribute("event", event);
        return "details";
    }

    @GetMapping("/about")
    public String showAbout() {
        return "about";
    }

    @GetMapping("/contact")
    public String showContact(Model model) {
        if (!model.containsAttribute("contactForm")) {
            model.addAttribute("contactForm", new ContactForm());
        }
        return "contact";
    }

    @PostMapping("/contact")
    public String processContact(@Valid @ModelAttribute("contactForm") ContactForm form, BindingResult result, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return "contact";
        }

        try {
            SimpleMailMessage msg = new SimpleMailMessage();
            msg.setFrom("website@ngo-1070.be");
            msg.setTo("admin@ngo-1070.be");
            msg.setReplyTo(form.getEmail());
            msg.setSubject("Nieuw bericht: " + form.getOnderwerp());
            msg.setText("Je hebt een bericht van " + form.getNaam() + " (" + form.getEmail() + ")\n\n" + form.getBericht());

            mailSender.send(msg);
            redirect.addFlashAttribute("msgSuccess", "Bedankt! Je bericht is verzonden.");
        } catch (Exception e) {
            redirect.addFlashAttribute("msgError", "Er liep iets mis bij het verzenden. Kijk Mailtrap na.");
        }

        return "redirect:/contact";
    }
}