package UserTasks.P1.service;


import UserTasks.P1.model.Step;
import UserTasks.P1.repository.StepRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class StepService {

    private final StepRepository stepRepository;

    public List<Step> getAllByTaskIdAndUserId(String userId, String taskId, Boolean isCompleted) {
        if (isCompleted != null) {
            return stepRepository.findByTaskIdAndTaskUserIdAndIsCompleted(taskId, userId, isCompleted);
        }
        return stepRepository.findByTaskIdAndTaskUserId(taskId, userId);
    }
}
