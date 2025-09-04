package bf.secure.web.webProtect.dto;

import lombok.*;
import java.time.LocalDateTime;

/**
 * DTO pour exposer les informations de paiement.
 * La durée (days) est envoyée par le frontend.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentDto {

    private Long id;

    private String username;   // Utilisateur qui a payé
    private Integer amount;    // Montant en FCFA
    private String provider;   // Opérateur : Orange, Moov, Telecel
    private String status;     // success, pending, failed

    private Integer days;      // Durée envoyée par le front (ex: 1, 7, 30)

    private LocalDateTime createdAt;
}
