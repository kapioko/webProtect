package bf.secure.web.webProtect.service;

import bf.secure.web.webProtect.dto.PlatformDto;

import java.util.List;

/**
 * Interface de service pour gérer les plateformes.
 */
public interface PlatformService {
    PlatformDto save(PlatformDto dto);       // Créer ou mettre à jour une plateforme
    List<PlatformDto> getAll();              // Récupérer toutes les plateformes
    PlatformDto getById(Long id);            // Récupérer une plateforme par ID
    void delete(Long id);                    // Supprimer une plateforme
}
