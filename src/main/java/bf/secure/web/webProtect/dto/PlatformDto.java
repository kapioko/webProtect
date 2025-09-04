package bf.secure.web.webProtect.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

/**
 * DTO pour représenter une plateforme (Facebook, Twitter, TikTok, etc.).
 * Sert à transférer les données sans exposer directement l'entité JPA.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PlatformDto {

    private Long id; // Identifiant unique

    @NotBlank(message = "Le nom de la plateforme est obligatoire")
    @Size(max = 100, message = "Nom de plateforme trop long")
    private String name; // Nom de la plateforme (facebook, site...)

    @Size(max = 255, message = "Description trop longue")
    private String description; // Description optionnelle
}
