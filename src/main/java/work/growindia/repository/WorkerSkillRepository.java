package work.growindia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import work.growindia.entity.WorkerSkill;

import java.util.List;
import java.util.UUID;

public interface WorkerSkillRepository extends JpaRepository<WorkerSkill, UUID> {

    List<WorkerSkill> findByWorkerProfileId(UUID workerProfileId);

    void deleteByWorkerProfileId(UUID workerProfileId);

    List<WorkerSkill> findByProblemIdAndActiveTrueAndVerifiedTrue(UUID problemId);
}

