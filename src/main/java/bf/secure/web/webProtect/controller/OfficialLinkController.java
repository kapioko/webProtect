package bf.secure.web.webProtect.controller;

import bf.secure.web.webProtect.dto.OfficialLinkDto;
import bf.secure.web.webProtect.entity.User;
import bf.secure.web.webProtect.repository.UserRepository;
import bf.secure.web.webProtect.service.OfficialLinkService;
import lombok.RequiredArgsConstructor;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Contrôleur REST exposant les endpoints liés aux liens officiels.
 * Accessible via /api/links
 */
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class OfficialLinkController {

    private final OfficialLinkService officialLinkService;

    private final UserRepository userRepository;

    // --- Zone ADMIN protégée ---
    @PostMapping("/admin/links")
    public OfficialLinkDto addLink(@Valid @RequestBody OfficialLinkDto dto) {
        return officialLinkService.save(dto);
    }

    @GetMapping("/admin/links")
    public List<OfficialLinkDto> getAll() {
        return officialLinkService.getAll();
    }

    // --- Zone PUBLIQUE ---
    @GetMapping("/public/secure/web/links/check")
    public ResponseEntity<?> checkLink(
            @RequestParam String url,
            @RequestParam String username,
            @RequestParam String deviceId) {

        // On recherche l'utilisateur par username
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        // Vérification que le compte n’est pas utilisé ailleurs
        if (user.getDeviceId() != null && !user.getDeviceId().equals(deviceId)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("⚠️ Compte déjà utilisé sur un autre téléphone !");
        }

        // Vérification de l’abonnement actif
        if (!user.getActive() || user.getSubscriptionExpiresAt().isBefore(LocalDateTime.now())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("❌ Protection désactivée : veuillez renouveler votre abonnement");
        }

        // Si tout est bon → on appelle le service de scan
        OfficialLinkDto result = officialLinkService.checkLink(url);
        return ResponseEntity.ok(result);
    }
}

