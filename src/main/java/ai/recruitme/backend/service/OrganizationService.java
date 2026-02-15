package ai.recruitme.backend.service;

import ai.recruitme.backend.model.Organization;
import ai.recruitme.backend.repository.OrganizationRepository;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class OrganizationService {

    private final OrganizationRepository organizationRepository;

    public OrganizationService(OrganizationRepository organizationRepository) {
        this.organizationRepository = organizationRepository;
    }

    public String getOrganizationLeadEmail(UUID orgId) {
        return organizationRepository.findById(orgId)
                .map(Organization::getLeadEmail)
                .orElseThrow(() -> new RuntimeException("Organization not found"));
    }

    public Organization updateOrganization(UUID orgId, Organization details) {
        Organization org = organizationRepository.findById(orgId)
                .orElseThrow(() -> new RuntimeException("Organization not found"));
        org.setName(details.getName());
        org.setLeadEmail(details.getLeadEmail());
        return organizationRepository.save(org);
    }
}