package bf.secure.web.webProtect.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Représente une institution officielle (banque, ministère, télécom, etc.).
 * Chaque institution peut avoir plusieurs liens officiels.
 */
@Entity
@Table(name = "institutions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Institution {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Identifiant unique

    @Column(nullable=false, length=255)
    private String name; // Nom de l'institution (ex: Ministère de la Santé)

    private String type; // Catégorie (banque, ministère, etc.)
    private String address; // Adresse physique
    private String city; // Ville de localisation
    private String contactPhone; // Numéro officiel
    private String contactEmail; // Email officiel

    private LocalDateTime createdAt = LocalDateTime.now(); // Date d'enregistrement

    // Une institution peut avoir plusieurs liens
    @OneToMany(mappedBy = "institution", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OfficialLink> links;
}
