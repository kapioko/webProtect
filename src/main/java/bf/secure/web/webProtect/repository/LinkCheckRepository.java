package bf.secure.web.webProtect.repository;

import bf.secure.web.webProtect.entity.LinkCheck;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

/**
 * Repository pour gérer l'historique des vérifications (link_checks).
 */
public interface LinkCheckRepository extends JpaRepository<LinkCheck, Long> {
    List<LinkCheck> findByUserId(String userId);
}
