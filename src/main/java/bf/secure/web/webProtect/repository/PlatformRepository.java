package bf.secure.web.webProtect.repository;

import bf.secure.web.webProtect.entity.Platform;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository pour les plateformes (Facebook, TikTok, etc.).
 */
public interface PlatformRepository extends JpaRepository<Platform, Long> {}
