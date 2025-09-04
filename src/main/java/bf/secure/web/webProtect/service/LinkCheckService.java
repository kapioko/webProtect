package bf.secure.web.webProtect.service;

import bf.secure.web.webProtect.entity.LinkCheck;
import java.util.List;

/**
 * Interface de service pour gérer les enregistrements d'historique des scans.
 */
public interface LinkCheckService {
    LinkCheck save(LinkCheck check); // Sauvegarde un nouveau check
    List<LinkCheck> getUserHistory(String userId); // Récupère l'historique d'un utilisateur
}
