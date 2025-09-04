package bf.secure.web.webProtect.controller;

import bf.secure.web.webProtect.dto.PaymentDto;
import bf.secure.web.webProtect.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller pour gérer les paiements.
 * Accessible via /api/payments
 */
@RestController
@RequestMapping("/api/public/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService service;

    /**
     * Enregistrer un nouveau paiement
     */
    @PostMapping
    public PaymentDto registerPayment(@RequestBody PaymentDto dto) {
        return service.registerPayment(dto);
    }

    /**
     * Lister tous les paiements
     */
    @GetMapping
    public List<PaymentDto> getAll() {
        return service.getAll();
    }

    /**
     * Lister les paiements d’un utilisateur donné
     */
    @GetMapping("/user/{username}")
    public List<PaymentDto> getByUsername(@PathVariable String username) {
        return service.getByUsername(username);
    }
}
