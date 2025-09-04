package bf.secure.web.webProtect.serviceImpl;

import bf.secure.web.webProtect.dto.PlatformDto;
import bf.secure.web.webProtect.entity.Platform;
import bf.secure.web.webProtect.repository.PlatformRepository;
import bf.secure.web.webProtect.service.PlatformService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implémentation de la logique métier pour Platform.
 */
@Service
@RequiredArgsConstructor
public class PlatformServiceImpl implements PlatformService {

    private final PlatformRepository repository;
    private final ModelMapper mapper = new ModelMapper();

    @Override
    public PlatformDto save(PlatformDto dto) {
        Platform platform = mapper.map(dto, Platform.class);
        return mapper.map(repository.save(platform), PlatformDto.class);
    }

    @Override
    public List<PlatformDto> getAll() {
        return repository.findAll().stream()
                .map(platform -> mapper.map(platform, PlatformDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public PlatformDto getById(Long id) {
        return repository.findById(id)
                .map(platform -> mapper.map(platform, PlatformDto.class))
                .orElse(null);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
