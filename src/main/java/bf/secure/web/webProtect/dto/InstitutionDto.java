package bf.secure.web.webProtect.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * DTO (Data Transfer Object) pour l'entité Institution.
 * Sert à exposer et recevoir uniquement les données utiles
 * sans exposer directement l'entité JPA.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InstitutionDto {

    private Long id; // Identifiant technique

    @NotBlank(message = "Le nom de l'institution est obligatoire")
    @Size(max = 255, message = "Nom trop long")
    private String name;

    @Size(max = 100, message = "Type trop long")
    private String type;

    @Size(max = 255, message = "Adresse trop longue")
    private String address;

    @Size(max = 100, message = "Nom de ville trop long")
    private String city;

    @Pattern(regexp = "^(\\+?[0-9 .-]{6,20})?$", message = "Numéro de téléphone invalide")
    private String contactPhone;

    @Email(message = "Adresse email invalide")
    private String contactEmail;

    private LocalDateTime createdAt;
}
