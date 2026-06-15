package be.enterpriseapps.ngoapp.config;

import be.enterpriseapps.ngoapp.model.Event;
import be.enterpriseapps.ngoapp.model.Location;
import be.enterpriseapps.ngoapp.repository.EventRepository;
import be.enterpriseapps.ngoapp.repository.LocationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.time.LocalDateTime;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initData(LocationRepository locRepo, EventRepository evtRepo) {
        return args -> {
            if (locRepo.count() == 0) {
                // Locaties
                Location loc1 = locRepo.save(new Location("RSCA Lotto Park", "Theo Ysayeelaan 1, 1070 Anderlecht", 21500));
                Location loc2 = locRepo.save(new Location("Gemeentelijk Jeugdcentrum", "Dapperheidsplein 12, 1070 Anderlecht", 150));
                Location loc3 = locRepo.save(new Location("Erasmus Campus", "Lenniksebaan 808, 1070 Anderlecht", 300));

                // Evenementen
                evtRepo.save(new Event(
                        "Voetbaltornooi voor de jeugd",
                        "Een groot voetbalfeest voor jongeren onder de 16 jaar. Ontdek lokaal talent en geniet van een sportieve namiddag.",
                        LocalDateTime.now().plusDays(5),
                        "Sportclub 1070",
                        "jeugd@sport1070.be",
                        loc1));

                evtRepo.save(new Event(
                        "Samenleesgroep",
                        "We lezen samen Nederlandstalige boeken om de taal beter onder de knie te krijgen. Iedereen is welkom!",
                        LocalDateTime.now().plusDays(2),
                        "Bibliotheek Anderlecht",
                        "info@bib-anderlecht.be",
                        loc2));

                evtRepo.save(new Event(
                        "Infosessie Studiekeuze",
                        "Twijfel je over wat je wil studeren volgend jaar? Kom naar deze gratis infosessie met studieadviseurs.",
                        LocalDateTime.now().plusDays(10),
                        "Erasmus Hogeschool",
                        "advies@erasmus.be",
                        loc3));

                evtRepo.save(new Event(
                        "Buurtontbijt & Netwerken",
                        "Leer je buren kennen tijdens een gezellig en gratis ontbijt verzorgd door vrijwilligers.",
                        LocalDateTime.now().plusDays(1),
                        "Eigen beheer",
                        "info@ngo-anderlecht.be",
                        loc2));
            }
        };
    }
}