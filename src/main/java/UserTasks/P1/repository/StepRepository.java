package UserTasks.P1.repository;

import UserTasks.P1.model.Step;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StepRepository extends JpaRepository<Step, String> {
    List<Step> findByTaskIdAndTaskUserId(String taskId, String userId);
    List<Step> findByTaskIdAndTaskUserIdAndIsCompleted(String taskId, String userId, Boolean isCompleted);
}
