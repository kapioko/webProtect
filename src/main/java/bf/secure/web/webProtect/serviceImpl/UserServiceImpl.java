package bf.secure.web.webProtect.service.impl;

import bf.secure.web.webProtect.dto.UserDto;
import bf.secure.web.webProtect.entity.User;
import bf.secure.web.webProtect.repository.UserRepository;
import bf.secure.web.webProtect.service.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implémentation du service utilisateur.
 */
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository repository;
    private final ModelMapper mapper = new ModelMapper();

    /**
     * methode new user
     * @param dto
     * @return
     */
    @Override
    public UserDto register(UserDto dto) {
        User user = mapper.map(dto, User.class);
        user.setCreatedAt(LocalDateTime.now());
        user.setActive(false); // Par défaut protection désactivée
        return mapper.map(repository.save(user), UserDto.class);
    }

    /**
     * methode active suscription
     * @param username
     * @param days
     * @return
     */
    @Override
    public UserDto activateSubscription(String username, int days) {
        User user = repository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        user.setActive(true);
        user.setSubscriptionExpiresAt(LocalDateTime.now().plusDays(days));

        return mapper.map(repository.save(user), UserDto.class);
    }

    /**
     * methode pour rechercher un user par username
     * @param username
     * @return
     */
    @Override
    public UserDto getByUsername(String username) {
        return repository.findByUsername(username)
                .map(user -> mapper.map(user, UserDto.class))
                .orElse(null);
    }

    /**
     * renvoie tous les users
     * @return
     */
    @Override
    public List<UserDto> getAll() {
        return repository.findAll().stream()
                .map(user -> mapper.map(user, UserDto.class))
                .collect(Collectors.toList());
    }

    /**
     * supprime un user
     * @param id
     */
    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
