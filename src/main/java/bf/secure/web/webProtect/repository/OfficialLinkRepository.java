package bf.secure.web.webProtect.repository;

import bf.secure.web.webProtect.entity.OfficialLink;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/**
 * Repository pour les liens officiels.
 * Fournit en plus une méthode personnalisée findByUrl().
 */
public interface OfficialLinkRepository extends JpaRepository<OfficialLink, Long> {
    Optional<OfficialLink> findByUrl(String url);

    // Recherche classique par domaine (ex: univ-ouaga.bf)
    Optional<OfficialLink> findByDomainIgnoreCase(String domain);

    // Recherche pour réseaux sociaux (ex: facebook.com/DouanesDuBurkinaFaso)
    Optional<OfficialLink> findBySocialIdentifiantIgnoreCase(String socialIdentifiant);
}
