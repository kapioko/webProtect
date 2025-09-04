package bf.secure.web.webProtect.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;

/**
 * DTO pour exposer les informations utilisateur
 * sans exposer directement l'entité JPA.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

    private Long id;

    @NotBlank(message = "Le username est obligatoire")
    @Size(max = 50, message = "Username trop long")
    private String username;

   // @NotBlank(message = "Le numéro de téléphone est obligatoire")
    @Pattern(regexp = "^(\\+?[0-9]{8,15})$", message = "Numéro de téléphone invalide")
    private String phone;

    @Email(message = "Email invalide")
    private String email;

    private Boolean active; // Protection activée ou pas

    private LocalDateTime subscriptionExpiresAt; // Expiration abonnement

    private String deviceId; // Identifiant unique du téléphone

    private LocalDateTime createdAt;
}
