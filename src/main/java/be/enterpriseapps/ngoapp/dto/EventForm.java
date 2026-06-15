package be.enterpriseapps.ngoapp.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

public class EventForm {
    @NotBlank(message = "De titel mag niet leeg zijn.")
    private String titel;

    @NotBlank(message = "Gelieve een omschrijving in te vullen.")
    private String omschrijving;

    @NotNull(message = "Kies een geldige datum en tijdstip.")
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime datumTijd;

    @NotBlank(message = "De naam van de organisatie is verplicht.")
    private String organisatie;

    @NotBlank(message = "E-mailadres is verplicht.")
    @Email(message = "Gelieve een geldig e-mailadres op te geven.")
    private String contactEmail;

    @NotNull(message = "Je moet een locatie selecteren.")
    private Long locatieId;

    public String getTitel() { return titel; }
    public void setTitel(String titel) { this.titel = titel; }
    public String getOmschrijving() { return omschrijving; }
    public void setOmschrijving(String omschrijving) { this.omschrijving = omschrijving; }
    public LocalDateTime getDatumTijd() { return datumTijd; }
    public void setDatumTijd(LocalDateTime datumTijd) { this.datumTijd = datumTijd; }
    public String getOrganisatie() { return organisatie; }
    public void setOrganisatie(String organisatie) { this.organisatie = organisatie; }
    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }
    public Long getLocatieId() { return locatieId; }
    public void setLocatieId(Long locatieId) { this.locatieId = locatieId; }
}