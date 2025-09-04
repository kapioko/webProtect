package bf.secure.web.webProtect.controller;

import bf.secure.web.webProtect.dto.UserDto;
import bf.secure.web.webProtect.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

/**
 * REST Controller pour gérer les utilisateurs.
 * Accessible via /api/users
 */
@RestController
@RequestMapping("/api/public/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    /**
     * Inscrire un nouvel utilisateur
     */
    @PostMapping("/register")
    public UserDto register(@Valid @RequestBody UserDto dto) {
        return service.register(dto);
    }

    /**
     * Activer l’abonnement d’un utilisateur
     * (ex: après confirmation de paiement)
     */
    @PostMapping("/{username}/activate")
    public UserDto activate(@PathVariable String username,
                            @RequestParam(defaultValue = "7") int days) {
        return service.activateSubscription(username, days);
    }

    /**
     * Récupérer un utilisateur par username
     */
    @GetMapping("/{username}")
    public UserDto getByUsername(@PathVariable String username) {
        return service.getByUsername(username);
    }

    /**
     * Lister tous les utilisateurs
     */
    @GetMapping
    public List<UserDto> getAll() {
        return service.getAll();
    }

    /**
     * Supprimer un utilisateur
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
