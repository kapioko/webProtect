package bf.secure.web.webProtect.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // L’utilisateur qui a payé
    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    private Integer amount; // montant en FCFA

    private String provider; // opérateur : Orange, Moov, Telecel

    private String status; // success, pending, failed

    private LocalDateTime createdAt = LocalDateTime.now();
}
