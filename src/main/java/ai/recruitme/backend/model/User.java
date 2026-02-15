package ai.recruitme.backend.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "users")
@Data
public class User implements UserDetails{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    @Column(name = "org_id")
    private UUID orgId; // Foreign key linking to Organization

    public enum Role {
        LEAD_HR,
        SUB_HR,
        CANDIDATE
    }

    @Column(nullable = false)
    private boolean active = true;

    private String phoneNumber;
    private LocalDate birthDate;
    private String gender;
    private String address;
    private String city;
    private String country;
    private String resumeUrl; // Stores the Supabase link

//    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Map your Role enum to a Spring Security authority 🛡️
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));    }

//    @Override
    public String getUsername() {
        return email; // Use email as the username 📧
    }

//    @Override
    public boolean isAccountNonExpired() { return true; }

//    @Override
    public boolean isAccountNonLocked() { return true; }

//    @Override
    public boolean isCredentialsNonExpired() { return true; }

//    @Override
    public boolean isEnabled() { return active; }

}