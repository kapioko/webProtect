package bf.secure.web.webProtect.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

/**
 * Représente un utilisateur PhoneProtect.
 * Identifié à la fois par un username et un numéro de téléphone unique.
 */
@Entity
@Table(name = "users")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nom d'utilisateur (peut être généré ou choisi)
    @Column(nullable = false, unique = true, length = 50)
    private String username;

    // Numéro de téléphone unique (clé métier principale)
    @Column(nullable = true, unique = true, length = 20)
    private String phone;

    // Adresse email optionnelle
    private String email;

    // Protection active ou non
    private Boolean active = false;

    // Date d’expiration de l’abonnement
    private LocalDateTime subscriptionExpiresAt;

    private LocalDateTime createdAt = LocalDateTime.now();

    // Identifiant unique de l’appareil (IMEI, Android ID ou généré côté app)
    @Column(unique = true)
    private String deviceId;
}
