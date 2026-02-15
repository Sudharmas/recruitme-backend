package ai.recruitme.backend.dto;

import lombok.Data;

@Data
public class SignupRequest {
    private String orgName;
    private String name;
    private String email;
    private String password;
}