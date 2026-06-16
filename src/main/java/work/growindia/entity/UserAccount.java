package work.growindia.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "user_accounts")
@Getter
@Setter
public class UserAccount extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String phoneNumber;

    @Column(unique = true)
    private String email;

    @Column(nullable = false)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    private boolean isActive = true;

    private boolean isVerified = false;

    public UUID getUserUuid(){
        return this.getId();
    }

    public Role getRole(){
        return this.role;
    }

}
