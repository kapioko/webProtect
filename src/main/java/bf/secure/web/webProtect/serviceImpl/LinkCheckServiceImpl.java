package bf.secure.web.webProtect.service.impl;

import bf.secure.web.webProtect.entity.LinkCheck;
import bf.secure.web.webProtect.repository.LinkCheckRepository;
import bf.secure.web.webProtect.service.LinkCheckService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LinkCheckServiceImpl implements LinkCheckService {

    private final LinkCheckRepository repository;

    @Override
    public LinkCheck save(LinkCheck check) {
        return repository.save(check);
    }

    @Override
    public List<LinkCheck> getUserHistory(String userId) {
        return repository.findByUserId(userId);
    }
}
