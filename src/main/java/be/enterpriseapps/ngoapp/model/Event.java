package be.enterpriseapps.ngoapp.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titel;

    @Column(length = 1000)
    private String omschrijving;

    private LocalDateTime datumTijd;
    private String organisatie;
    private String contactEmail;

    @ManyToOne
    @JoinColumn(name = "location_id", nullable = false)
    private Location locatie;

    public Event() {}

    public Event(String titel, String omschrijving, LocalDateTime datumTijd, String organisatie, String contactEmail, Location locatie) {
        this.titel = titel;
        this.omschrijving = omschrijving;
        this.datumTijd = datumTijd;
        this.organisatie = organisatie;
        this.contactEmail = contactEmail;
        this.locatie = locatie;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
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
    public Location getLocatie() { return locatie; }
    public void setLocatie(Location locatie) { this.locatie = locatie; }
}
public class Event {
}
