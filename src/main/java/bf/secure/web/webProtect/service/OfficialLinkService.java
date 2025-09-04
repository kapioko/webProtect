package bf.secure.web.webProtect.service;

import bf.secure.web.webProtect.dto.OfficialLinkDto;
import java.util.List;

/**
 * Interface définissant les services métiers pour OfficialLink.
 */
public interface OfficialLinkService {
    OfficialLinkDto save(OfficialLinkDto dto); // Créer ou maj un lien
    List<OfficialLinkDto> getAll(); // Liste de tous les liens
    OfficialLinkDto checkLink(String url); // Vérifie si un lien est officiel
}
