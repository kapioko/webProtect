package bf.secure.web.webProtect.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Représente une plateforme (Facebook, Twitter, TikTok, Site, Email, etc.).
 * Chaque lien officiel est associé à une plateforme.
 */
@Entity
@Table(name = "platforms")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Platform {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Identifiant unique

    @Column(nullable = false, unique = true, length = 100)
    private String name; // Nom de la plateforme (facebook, site...)

    private String description; // Description optionnelle
}
