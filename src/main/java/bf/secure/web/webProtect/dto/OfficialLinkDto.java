package bf.secure.web.webProtect.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Email;

import lombok.*;

/**
 * DTO pour exposer un lien officiel et ses infos associées.
 * Contient en plus les informations de l'institution
 * pour faciliter la vérification côté application mobile.
 */
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class OfficialLinkDto {

    private Long id; // identifiant technique du lien

    // ========================
    // Informations institution
    // ========================

    @NotBlank(message = "Le nom de l'institution est obligatoire")
    @Size(max = 255, message = "Nom de l'institution trop long")
    private String institutionName;

    @Size(max = 100, message = "Type d'institution trop long")
    private String institutionType;

    @Size(max = 255, message = "Adresse trop longue")
    private String institutionAddress;

    @Size(max = 100, message = "Nom de ville trop long")
    private String institutionCity;

    @Pattern(regexp = "^(\\+?[0-9 .-]{6,20})?$", message = "Numéro de téléphone invalide")
    private String institutionContactPhone;

    @Email(message = "Adresse email invalide")
    private String institutionContactEmail;

    // ========================
    // Informations plateforme
    // ========================

    @NotBlank(message = "Le nom de la plateforme est obligatoire")
    private String platformName;

    // ========================
    // Informations lien
    // ========================

    @NotBlank(message = "L'URL du lien est obligatoire")
    @Size(max = 500, message = "URL trop longue")
    @Pattern(regexp = "^(http|https)://.*$", message = "L'URL doit commencer par http:// ou https://")
    private String url;

    private Boolean verified = true; // true si validé officiellement
}
