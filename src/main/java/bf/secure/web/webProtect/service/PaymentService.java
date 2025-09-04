package bf.secure.web.webProtect.service;

import bf.secure.web.webProtect.dto.PaymentDto;
import java.util.List;

/**
 * Service pour gérer les paiements.
 */
public interface PaymentService {
    PaymentDto registerPayment(PaymentDto dto);   // Enregistrer un paiement
    List<PaymentDto> getAll();                    // Lister tous les paiements
    List<PaymentDto> getByUsername(String username); // Paiements d’un utilisateur
}
