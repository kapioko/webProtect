package bf.secure.web.webProtect.serviceImpl;

import bf.secure.web.webProtect.dto.OfficialLinkDto;
import bf.secure.web.webProtect.entity.LinkCheck;
import bf.secure.web.webProtect.entity.OfficialLink;
import bf.secure.web.webProtect.repository.OfficialLinkRepository;
import bf.secure.web.webProtect.service.LinkCheckService;
import bf.secure.web.webProtect.service.OfficialLinkService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.net.URL;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implémentation de la logique métier pour gérer les liens officiels.
 */
@Service
@RequiredArgsConstructor
public class OfficialLinkServiceImpl implements OfficialLinkService {


    private final OfficialLinkRepository officialLinkRepository;

    private final LinkCheckService linkCheckService;

    private final ModelMapper mapper = new ModelMapper();

    /**
     * methode pour save
     * @param dto
     * @return
     */
    @Override
    public OfficialLinkDto save(OfficialLinkDto dto) {
        try {
            // Construire l'URL pour analyse
            URL url = new URL(dto.getUrl());

            String host = normalizeHost(url.getHost());
            String path = normalizePath(url.getPath());

            // Si domaine est un réseau social → on crée un socialIdentifiant
            String socialIdentifiant = null;
            if (isSocialDomain(host)) {
                // Concatène host + identifiant extrait du path
                // Exemple: facebook.com/DouanesDuBurkinaFaso
                if (path != null && !path.isEmpty()) {
                    socialIdentifiant = host + path;
                } else {
                    socialIdentifiant = host; // fallback (rare)
                }
            }

            // Mapper DTO → Entity
            OfficialLink link = mapper.map(dto, OfficialLink.class);
            link.setDomain(host);
            link.setSocialIdentifiant(socialIdentifiant);

            // Persiste et retourne DTO
            OfficialLink saved = officialLinkRepository.save(link);
            return mapper.map(saved, OfficialLinkDto.class);

        } catch (Exception e) {
            throw new RuntimeException("URL invalide : " + dto.getUrl(), e);
        }
    }


    /**
     * methode pour retourner toutes la liste complete
     * @return
     */
    @Override
    public List<OfficialLinkDto> getAll() {
        return officialLinkRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    /**
     * methode checklink
     * @param url
     * @return
     */
    @Cacheable("officialLinks")
    @Override
    public OfficialLinkDto checkLink(String url) {
        String userId = "anonymous"; // ⚠️ à remplacer par un vrai identifiant unique de l’utilisateur (deviceId, JWT...)

        try {
            URL parsed = new URL(url);
            String host = normalizeHost(parsed.getHost());
            String path = normalizePath(parsed.getPath());

            OfficialLinkDto result = null;
            String status = "danger"; // par défaut on suppose dangereux
            String source = "local_db";

            // Cas réseaux sociaux → recherche par social_identifiant
            if (isSocialDomain(host)) {
                String socialIdentifiant = host + extractSocialIdentifiant(path);

                result = officialLinkRepository.findBySocialIdentifiantIgnoreCase(socialIdentifiant)
                        .map(this::mapToDto)
                        .orElse(null);
            } else {
                // Cas sites institutionnels → recherche par domaine
                result = officialLinkRepository.findByDomainIgnoreCase(host)
                        .filter(link -> isMatchingUrl(url, link.getUrl()))
                        .map(this::mapToDto)
                        .orElse(null);
            }

            // Déterminer le status
            if (result != null && Boolean.TRUE.equals(result.getVerified())) {
                status = "valide";
            } else if (result != null) {
                status = "suspect";
            }

            // Enregistrer dans l’historique
            LinkCheck check = new LinkCheck();
            check.setUserId(userId);
            check.setUrl(url);
            check.setStatus(status);
            check.setSource(source);
            linkCheckService.save(check);

            return result;

        } catch (Exception e) {
            // Enregistrer tentative échouée comme "danger"
            LinkCheck check = new LinkCheck();
            check.setUserId("anonymous");
            check.setUrl(url);
            check.setStatus("danger");
            check.setSource("parse_error");
            linkCheckService.save(check);

            return null;
        }
    }


    /**
     * Vérifie si une URL correspond à une URL officielle enregistrée (cas institutionnel).
     */
    private boolean isMatchingUrl(String inputUrl, String officialUrl) {
        try {
            URL input = new URL(inputUrl);
            URL official = new URL(officialUrl);

            String inputHost = normalizeHost(input.getHost());
            String officialHost = normalizeHost(official.getHost());

            if (!inputHost.equalsIgnoreCase(officialHost)) {
                return false;
            }

            String inputPath = normalizePath(input.getPath());
            String officialPath = normalizePath(official.getPath());

            return officialPath.isEmpty() || inputPath.equalsIgnoreCase(officialPath);

        } catch (Exception e) {
            return false;
        }
    }

    /**
     * fonction pour extraite le path identifiant
     * @param path
     * @return
     */
    private String extractSocialIdentifiant(String path) {
        if (path == null) return "";
        String clean = path.replaceAll("^/+", ""); // supprime les /
        if (clean.isEmpty()) return "";
        return "/" + clean.split("/")[0]; // garde seulement le premier segment
    }

    /**
     * Normalise le chemin (supprime les / de fin, met en minuscule)
     * @param path
     * @return
     */
    private String normalizePath(String path) {
        if (path == null) return "";
        return path.replaceAll("/+$", "");
    }

    /**
     * fonction pour extraire le domains
     * Normalise le host (supprime www. et met en minuscule)
     * @param host
     * @return
     */
    private String normalizeHost(String host) {
        if (host == null) return "";
        host = host.toLowerCase();
        return host.startsWith("www.") ? host.substring(4) : host;
    }

    /**
     * Détermine si le domaine est un réseau social connu
     * @param host
     * @return
     */
    private boolean isSocialDomain(String host) {
        return host.endsWith("facebook.com")
                || host.endsWith("twitter.com")
                || host.endsWith("x.com")
                || host.endsWith("instagram.com")
                || host.endsWith("linkedin.com")
                || host.endsWith("tiktok.com")
                || host.endsWith("youtube.com");
    }


    /**
     * Convertit un OfficialLink (Entity) en OfficialLinkDto enrichi.
     */
    private OfficialLinkDto mapToDto(OfficialLink link) {
        OfficialLinkDto dto = new OfficialLinkDto();
        dto.setId(link.getId());
        dto.setUrl(link.getUrl());
        dto.setVerified(link.getVerified());

        // Institution
        if (link.getInstitution() != null) {
            dto.setInstitutionName(link.getInstitution().getName());
            dto.setInstitutionType(link.getInstitution().getType());
            dto.setInstitutionAddress(link.getInstitution().getAddress());
            dto.setInstitutionCity(link.getInstitution().getCity());
            dto.setInstitutionContactPhone(link.getInstitution().getContactPhone());
            dto.setInstitutionContactEmail(link.getInstitution().getContactEmail());
        }

        // Platform
        if (link.getPlatform() != null) {
            dto.setPlatformName(link.getPlatform().getName());
        }

        return dto;
    }

}
