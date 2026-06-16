package work.growindia.service.Impl;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import work.growindia.dto.CreateWorkerSkillRequest;
import work.growindia.entity.*;
import work.growindia.repository.*;
import work.growindia.service.WorkerSkillService;
import java.math.BigDecimal;
@Service
@RequiredArgsConstructor
@Transactional
public class WorkerSkillServiceImpl implements WorkerSkillService {

    private final WorkerSkillRepository workerSkillRepository;
    private final WorkerProfileRepository workerProfileRepository;
    private final ProblemRepository problemRepository;
    private final SubCategoryRepository subCategoryRepository;

    @Override
    public void saveWorkerSkills(CreateWorkerSkillRequest request) {

        WorkerProfile workerProfile = workerProfileRepository
                .findById(request.getWorkerProfileId())
                .orElseThrow(() -> new RuntimeException("Worker profile not found"));

        // Delete old skills (MVP strategy)
        workerSkillRepository.deleteByWorkerProfileId(workerProfile.getId());

        for (CreateWorkerSkillRequest.SkillItem item : request.getSkills()) {

            WorkerSkill workerSkill = new WorkerSkill();
            workerSkill.setWorkerProfile(workerProfile);

            // -------------------------
            // Skill / Service Based
            // -------------------------
            if (item.getProblemId() != null) {

                Problem problem = problemRepository
                        .findById(item.getProblemId())
                        .orElseThrow(() -> new RuntimeException("Problem not found"));

                if (item.getPrice() == null) {
                    throw new RuntimeException("Price is required for service skill");
                }

                // 🔥 PRICE RANGE VALIDATION
                BigDecimal workerPrice = item.getPrice();

                if (workerPrice.compareTo(problem.getMinPrice()) < 0 ||
                        workerPrice.compareTo(problem.getMaxPrice()) > 0) {

                    throw new RuntimeException(
                            "Price must be between " +
                                    problem.getMinPrice() + " and " +
                                    problem.getMaxPrice()
                    );
                }

                workerSkill.setProblem(problem);
                workerSkill.setPrice(workerPrice);
            }
            // -------------------------
            // Daily Job
            // -------------------------
            else if (item.getSubCategoryId() != null) {

                SubCategory subCategory = subCategoryRepository
                        .findById(item.getSubCategoryId())
                        .orElseThrow(() -> new RuntimeException("SubCategory not found"));

                if (item.getDailyRate() == null) {
                    throw new RuntimeException("Daily rate is required for daily job");
                }

                workerSkill.setSubCategory(subCategory);
                workerSkill.setDailyRate(item.getDailyRate());
            }
            else {
                throw new RuntimeException("Invalid skill configuration");
            }

            workerSkillRepository.save(workerSkill);
        }
    }


}
