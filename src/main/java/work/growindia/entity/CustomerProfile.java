package work.growindia.entity;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.Type;
import org.hibernate.type.SqlTypes;
import work.growindia.entity.BaseEntity;
import work.growindia.entity.UserAccount;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "customer_profiles")
@Getter
@Setter
public class CustomerProfile extends BaseEntity {

    @OneToOne(optional = false)
    @JoinColumn(name = "user_account_id", unique = true)
    private UserAccount userAccount;

    @Column(nullable = false)
    private String fullName;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "addresses_json", columnDefinition = "jsonb")
    private String addressesJson;


    private String city;

    private String area;

    private String preferredLanguage;

    private boolean isVerified = false;
}

