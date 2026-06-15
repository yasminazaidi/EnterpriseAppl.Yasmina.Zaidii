package be.enterpriseapps.ngoapp.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class ContactForm {
    @NotBlank(message = "Je naam is verplicht.")
    private String naam;

    @NotBlank(message = "E-mailadres is verplicht.")
    @Email(message = "Geef een geldig e-mailadres in.")
    private String email;

    @NotBlank(message = "Onderwerp is verplicht.")
    private String onderwerp;

    @NotBlank(message = "Het bericht mag niet leeg zijn.")
    private String bericht;

    public String getNaam() { return naam; }
    public void setNaam(String naam) { this.naam = naam; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getOnderwerp() { return onderwerp; }
    public void setOnderwerp(String onderwerp) { this.onderwerp = onderwerp; }
    public String getBericht() { return bericht; }
    public void setBericht(String bericht) { this.bericht = bericht; }
}