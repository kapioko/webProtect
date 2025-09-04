package bf.secure.web.webProtect.service.impl;

import bf.secure.web.webProtect.dto.PaymentDto;
import bf.secure.web.webProtect.entity.Payment;
import bf.secure.web.webProtect.entity.User;
import bf.secure.web.webProtect.repository.PaymentRepository;
import bf.secure.web.webProtect.repository.UserRepository;
import bf.secure.web.webProtect.service.PaymentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implémentation de la logique métier pour Payment.
 */
@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;
    private final ModelMapper mapper = new ModelMapper();

    @Transactional
    @Override
    public PaymentDto registerPayment(PaymentDto dto) {
        // verifie si l'utilisateur existe
        User user = userRepository.findByUsername(dto.getUsername())
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        // Sauvegarde du paiement
        Payment payment = new Payment();
        payment.setUser(user);
        payment.setAmount(dto.getAmount());
        payment.setProvider(dto.getProvider());
        payment.setStatus(dto.getStatus());
        payment.setCreatedAt(LocalDateTime.now());
        paymentRepository.save(payment);

        // Si paiement réussi → activer l'utilisateur
        if ("success".equalsIgnoreCase(dto.getStatus())) {
            user.setActive(true);

            int duration = dto.getDays() != null ? dto.getDays() : 7; // défaut 7 jours
            user.setSubscriptionExpiresAt(LocalDateTime.now().plusDays(duration));

            userRepository.save(user);
        }
        return mapper.map(payment, PaymentDto.class);
    }

    /**
     * renvoie la liste des paiements
     * @return
     */
    @Override
    public List<PaymentDto> getAll() {
        return paymentRepository.findAll().stream()
                .map(p -> mapper.map(p, PaymentDto.class))
                .collect(Collectors.toList());
    }

    /**
     * renvoie user par username
     * @param username
     * @return
     */
    @Override
    public List<PaymentDto> getByUsername(String username) {
        return paymentRepository.findByUserUsername(username).stream()
                .map(p -> mapper.map(p, PaymentDto.class))
                .collect(Collectors.toList());
    }
}
