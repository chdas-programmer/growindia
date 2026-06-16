package work.growindia.repository;

import work.growindia.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserAccountRepository extends JpaRepository<UserAccount, UUID> {

    Optional<UserAccount> findByPhoneNumber(String phoneNumber);

    Optional<UserAccount> findByEmail(String email);
}
