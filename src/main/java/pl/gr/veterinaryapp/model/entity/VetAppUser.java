package pl.gr.veterinaryapp.model.entity;

import lombok.Builder;
import lombok.Data;
import org.springframework.security.crypto.password.PasswordEncoder;
import pl.gr.veterinaryapp.model.dto.UserDto;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

@Entity
@Data
@Builder
@Table(name = "users")
public class VetAppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "role_id", referencedColumnName = "id", nullable = false)
    private Role role;

    @NotNull
    private String password;

    @NotNull
    private String username;

    public static VetAppUser create(UserDto user, PasswordEncoder encoder) {
        return VetAppUser.builder()
                .username(user.getUsername())
                .password(encoder.encode(user.getPassword()))
                .role(new Role(user.getRole()))
                .build();
    }
}
