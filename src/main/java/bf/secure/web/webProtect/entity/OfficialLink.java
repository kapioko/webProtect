package bf.secure.web.webProtect.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

/**
 * Représente un lien officiel (URL) appartenant à une institution
 * et hébergé sur une plateforme donnée.
 */
@Entity
@Table(name = "official_links")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class OfficialLink {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Institution à laquelle appartient ce lien
    @ManyToOne(optional=false)
    @JoinColumn(name = "institution_id")
    private Institution institution;

    // Plateforme associée à ce lien
    @ManyToOne(optional=false)
    @JoinColumn(name = "platform_id")
    private Platform platform;

    @Column(nullable=false, unique=true)
    private String url; // URL officiel

    @Column(nullable=false)
    private String domain; // URL officiel

    @Column(nullable=true)
    private String socialIdentifiant;

    private Boolean verified = true; // Statut validé ou non

    private LocalDateTime createdAt = LocalDateTime.now(); // Date d'ajout
}
