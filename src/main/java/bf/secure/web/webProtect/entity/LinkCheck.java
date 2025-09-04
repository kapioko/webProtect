package bf.secure.web.webProtect.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

/**
 * Historique des vérifications effectuées par les utilisateurs.
 * Permet de tracer et d'analyser les liens scannés.
 */
@Entity
@Table(name = "link_checks")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class LinkCheck {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Identifiant utilisateur (UUID ou deviceId)
    private String userId;

    // URL scannée
    @Column(nullable=false)
    private String url;

    // Résultat du scan : "safe", "suspect", "danger"
    @Column(nullable=false)
    private String status;

    // Source de la vérification : local_db, google_safe_browsing, phishtank
    private String source;

    // Date et heure du scan
    private LocalDateTime createdAt = LocalDateTime.now();
}
