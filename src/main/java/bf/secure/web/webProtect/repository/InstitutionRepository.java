package bf.secure.web.webProtect.repository;

import bf.secure.web.webProtect.entity.Institution;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository pour les institutions.
 * Hérite de toutes les méthodes CRUD de JpaRepository.
 */
public interface InstitutionRepository extends JpaRepository<Institution, Long> {}
