package bf.secure.web.webProtect.controller;

import bf.secure.web.webProtect.dto.PlatformDto;
import bf.secure.web.webProtect.service.PlatformService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

/**
 * Contrôleur REST pour gérer les plateformes.
 * Accessible via /api/admin/platforms
 */
@RestController
@RequestMapping("/api/admin/platforms")
@RequiredArgsConstructor
public class PlatformController {

    private final PlatformService service;

    /**
     * Créer ou mettre à jour une plateforme
     */
    @PostMapping
    public PlatformDto save(@Valid @RequestBody PlatformDto dto) {
        return service.save(dto);
    }

    /**
     * Récupérer toutes les plateformes
     */
    @GetMapping
    public List<PlatformDto> getAll() {
        return service.getAll();
    }

    /**
     * Récupérer une plateforme par ID
     */
    @GetMapping("/{id}")
    public PlatformDto getById(@PathVariable Long id) {
        return service.getById(id);
    }

    /**
     * Supprimer une plateforme
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
