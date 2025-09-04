package bf.secure.web.webProtect.serviceImpl;

import bf.secure.web.webProtect.dto.InstitutionDto;
import bf.secure.web.webProtect.entity.Institution;
import bf.secure.web.webProtect.repository.InstitutionRepository;
import bf.secure.web.webProtect.service.InstitutionService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implémentation de la logique métier pour Institution.
 */
@Service
@RequiredArgsConstructor
public class InstitutionServiceImpl implements InstitutionService {

    private final InstitutionRepository repository;
    private final ModelMapper mapper = new ModelMapper();

    @Override
    public InstitutionDto save(InstitutionDto dto) {
        Institution institution = mapper.map(dto, Institution.class);
        return mapper.map(repository.save(institution), InstitutionDto.class);
    }

    @Override
    public List<InstitutionDto> getAll() {
        return repository.findAll().stream()
                .map(institution -> mapper.map(institution, InstitutionDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public InstitutionDto getById(Long id) {
        return repository.findById(id)
                .map(institution -> mapper.map(institution, InstitutionDto.class))
                .orElse(null);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
