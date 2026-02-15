package ai.recruitme.backend.service;

import ai.recruitme.backend.model.Message;
import ai.recruitme.backend.model.Shortlist;
import ai.recruitme.backend.model.User;
import ai.recruitme.backend.repository.MessageRepository;
import ai.recruitme.backend.repository.ShortlistRepository;
import ai.recruitme.backend.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class MessageService {

    private final MessageRepository messageRepository;
    private final ShortlistRepository shortlistRepository;
    private final UserRepository userRepository;
    private final OrganizationService organizationService;

    public MessageService(MessageRepository messageRepository,
                          ShortlistRepository shortlistRepository,
                          UserRepository userRepository,
                          OrganizationService organizationService) {
        this.messageRepository = messageRepository;
        this.shortlistRepository = shortlistRepository;
        this.userRepository = userRepository;
        this.organizationService = organizationService;
    }

    @Transactional
    public Message connectAndShortlist(UUID senderId, UUID receiverId, UUID jobId, String content) {
        // 1. Identify the sender and their organization
        User sender = userRepository.findById(senderId)
                .orElseThrow(() -> new RuntimeException("Sender not found"));

        // 2. Fetch Lead HR Email for identity consistency
        String leadEmail = organizationService.getOrganizationLeadEmail(sender.getOrgId());

        // 3. Logic: Add to Shortlist (The Job Bucket)
        Shortlist shortlist = new Shortlist();
        shortlist.setJobId(jobId);
        shortlist.setCandidateId(receiverId);
        shortlist.setOrgId(sender.getOrgId());
        shortlistRepository.save(shortlist);

        // 4. Logic: Log Message to msg-DB
        Message message = new Message();
        message.setOrgId(sender.getOrgId());
        message.setSenderId(senderId);
        message.setReceiverId(receiverId);
        message.setContent(content);
        message.setLeadEmailUsed(leadEmail);

        // This triggers the "Mail inside app" view for the candidate
        return messageRepository.save(message);
    }


    // ... imports and repositories ...




        public List<Message> getMessagesByOrg(UUID orgId) {
            // Logic for fetching organization-wide audit logs
            return messageRepository.findByOrgIdOrderBySentAtDesc(orgId);
        }
    }
