package bf.secure.web.webProtect.service;

import bf.secure.web.webProtect.dto.UserDto;
import java.util.List;

/**
 * Service pour gérer les utilisateurs.
 */
public interface UserService {
    UserDto register(UserDto dto);                  // Enregistrer un nouvel utilisateur
    UserDto activateSubscription(String username, int days); // Activer abonnement (ex: après paiement)
    UserDto getByUsername(String username);         // Récupérer un utilisateur
    List<UserDto> getAll();                         // Récupérer tous les utilisateurs
    void delete(Long id);                           // Supprimer un utilisateur
}
