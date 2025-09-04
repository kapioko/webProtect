package bf.secure.web.webProtect.repository;

import bf.secure.web.webProtect.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

/**
 * Repository pour gérer les paiements.
 */
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByUserUsername(String username);
}
