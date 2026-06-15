# NGO-1070 Events Application

Een robuuste Spring Boot webapplicatie ontwikkeld voor een lokale NGO in Anderlecht. Deze applicatie stelt de organisatie in staat om evenementen te beheren,
te koppelen aan specifieke locaties, en biedt een functioneel contactformulier met e-mailfunctionaliteit via Mailtrap.

---

##  Kenmerken

* **Evenementenbeheer:** Bekijk de top 10 nieuwste evenementen op de startpagina en voeg nieuwe evenementen toe via een gevalideerd formulier.
* **Locatiekoppeling:** Elk evenement is via een `@ManyToOne` database-relatie gekoppeld aan een specifieke fysieke locatie met een gedefinieerde capaciteit.
* **Data Seeding:** Automatische database-populatie bij de eerste opstart met herkenbare testlocaties in Anderlecht (o.a. RSCA Lotto Park, Erasmus Campus).
* **Formuliervalidatie:** Server-side validatie met `jakarta.validation` (`@NotBlank`, `@Email`, `@NotNull`) om datacorruptie te voorkomen.
* **Contact & Mail functionaliteit:** Een werkend contactformulier dat gebruikmaakt van `JavaMailSender` om berichten door te sturen naar een SMTP-sandbox (Mailtrap).

---

## Projectstructuur

Het project is gestructureerd volgens de officiële Spring Boot conventies onder het package `be.enterpriseapps.ngoapp`:
Technologieën & Vereisten
Java 17 of hoger

Spring Boot 3.x

Spring Data JPA (met automatische H2 of MySQL/PostgreSQL configuratie)

Thymeleaf (voor de Front-End HTML templates)

Jakarta Validation (voor formuliercontroles)

Mailtrap (voor het testen van de e-mailfunctionaliteit)
Start de applicatie via IntelliJ:

Open het project in IntelliJ IDEA.

Laat Maven alle dependencies indexeren.

Run de applicatie via de DemoApplication.java klasse.

---

##  Gebruik van AI-Tools

Tijdens de ontwikkeling van dit project is er gebruikgemaakt van een AI-collaborator (Generative AI) voor de volgende technische aspecten:

1. **Debugging & Refactoring van de Mappenstructuur:**
    * Door het samenvoegen van code uit verschillende bronnen ontstonden er conflicten tussen de package-namen (`com.example.demo` versus `be.enterpriseapps.ngoapp`).
    * AI is ingezet om foutmeldingen zoals `package does not exist` en `class, interface, enum, or record expected` (veroorzaakt door dubbele package-declaraties en foutieve DTO-packages) systematisch te analyseren en de code te herstructureren naar een zuivere Spring Boot mappenstructuur.

2. **Mailtrap Integratie & SMTP Configuratie:**
    * AI is gebruikt voor het genereren en optimaliseren van de `MailConfig.java` klasse om een stabiele verbinding op te zetten met de Mailtrap SMTP Sandbox via poort `2525`.
    * Er is ondersteuning geboden bij het troubleshooten van SMTP-authenticatie en het verifiëren van de benodigde Maven-dependencies (`spring-boot-starter-mail`) in de `pom.xml`.

```text
src/main/java/be/enterpriseapps/ngoapp/
├── config/
│   ├── DataSeeder.java         # Vult de database met initiële locaties en events
│   └── MailConfig.java         # Mailtrap SMTP configuratie
├── controller/
│   └── WebController.java      # HTTP-endpoints voor de paginalogica (Thymeleaf UI)
├── dto/
│   ├── ContactForm.java        # Request object + validatie voor het contactformulier
│   └── EventForm.java          # Request object + validatie voor het aanmaken van events
├── model/
│   ├── Event.java              # JPA Entiteit voor Evenementen
│   └── Location.java           # JPA Entiteit voor Locaties
└── repository/
    ├── EventRepository.java    # Database queries voor Evenementen
    └── LocationRepository.java # Database queries voor Locaties



Open de applicatie in je browser:

Plaintext
http://localhost:8080
 Database Relatie Diagram
De applicatie maakt gebruik van een relationele database-opzet waarbij meerdere evenementen gekoppeld kunnen zijn aan één specifieke locatie:

Plaintext
  +------------------+               +------------------+
  |      EVENT       |               |     LOCATION     |
  +------------------+               +------------------+
  | id (PK)          |               | id (PK)          |
  | titel            |               | naam             |
  | omschrijving     | N           1 | adres            |
  | datum_tijd       |------------>| capaciteit       |
  | organisatie      |               +------------------+
  | contact_email    |
  | location_id (FK) |
  +-----------------
