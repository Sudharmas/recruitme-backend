package ai.recruitme.backend.controller;

import ai.recruitme.backend.model.Organization;
import ai.recruitme.backend.repository.OrganizationRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.UUID;

public class OrganizationController {
    private final OrganizationRepository orgRepository;

    public OrganizationController(OrganizationRepository orgRepository) {
        this.orgRepository = orgRepository;
    }


    @PreAuthorize("hasAuthority('LEAD_HR')")
    @PutMapping("/api/v1/org/{id}")
    public ResponseEntity<Organization> updateOrg(@PathVariable UUID id, @RequestBody Organization update) {
        Organization org = orgRepository.findById(id).orElseThrow();
        org.setName(update.getName());
        org.setLeadEmail(update.getLeadEmail()); // This is the "Identity" for all outgoing mail
        return ResponseEntity.ok(orgRepository.save(org));
    }

    @PreAuthorize("hasAuthority('LEAD_HR')")
    @PutMapping("/update")
    public ResponseEntity<Organization> updateOrg(@RequestBody Organization orgDetails, @RequestParam UUID orgId) {
        Organization org = orgRepository.findById(orgId)
                .orElseThrow(() -> new RuntimeException("Org not found"));

        org.setName(orgDetails.getName());
        org.setLeadEmail(orgDetails.getLeadEmail()); // Updates the central identity

        return ResponseEntity.ok(orgRepository.save(org));
    }
}
