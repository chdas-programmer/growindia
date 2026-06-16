package work.growindia.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "categories")
@Getter
@Setter
public class Category extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String name; // SKILL_BASED, SERVICE_BASED, DAILY_JOB

    private Boolean active = true;

    @OneToMany(mappedBy = "category")
    private List<SubCategory> subCategories;
}

