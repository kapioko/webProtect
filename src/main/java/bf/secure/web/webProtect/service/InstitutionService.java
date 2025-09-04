package bf.secure.web.webProtect.service;

import bf.secure.web.webProtect.dto.InstitutionDto;

import java.util.List;

/**
 * Interface de service pour gérer les institutions.
 */
public interface InstitutionService {
    InstitutionDto save(InstitutionDto dto); // Créer ou mettre à jour
    List<InstitutionDto> getAll(); // Récupérer toutes les institutions
    InstitutionDto getById(Long id); // Récupérer par ID
    void delete(Long id); // Supprimer une institution
}
