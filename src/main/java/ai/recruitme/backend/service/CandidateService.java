package ai.recruitme.backend.service;

import ai.recruitme.backend.model.Candidate;
import ai.recruitme.backend.repository.CandidateRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class CandidateService {

    private final CandidateRepository candidateRepository;

    public CandidateService(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    public Candidate addCandidate(Candidate candidate, UUID orgId) {
        candidate.setOrgId(orgId);
        return candidateRepository.save(candidate);
    }

    public List<Candidate> getLakeByOrg(UUID orgId) {
        return candidateRepository.findByOrgId(orgId);
    }
}