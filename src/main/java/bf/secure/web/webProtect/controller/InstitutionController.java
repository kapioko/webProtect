package bf.secure.web.webProtect.controller;

import bf.secure.web.webProtect.dto.InstitutionDto;
import bf.secure.web.webProtect.service.InstitutionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

/**
 * Contrôleur REST pour gérer les institutions.
 * Accessible via /api/admin/institutions (sécurisé pour admin).
 */
@RestController
@RequestMapping("/api/admin/institutions")
@RequiredArgsConstructor
public class InstitutionController {

    private final InstitutionService service;

    /**
     * Créer ou mettre à jour une institution
     */
    @PostMapping
    public InstitutionDto save(@Valid @RequestBody InstitutionDto dto) {
        return service.save(dto);
    }

    /**
     * Récupérer toutes les institutions
     */
    @GetMapping
    public List<InstitutionDto> getAll() {
        return service.getAll();
    }

    /**
     * Récupérer une institution par son ID
     */
    @GetMapping("/{id}")
    public InstitutionDto getById(@PathVariable Long id) {
        return service.getById(id);
    }

    /**
     * Supprimer une institution
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
