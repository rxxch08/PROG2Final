package UserTasks.P1.service;


import UserTasks.P1.dto.TaskDTO;
import UserTasks.P1.repository.TaskRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public List<TaskDTO> getTasksByUserId(String userId) {
        return taskRepository.findByUserId(userId).stream()
                .map(task -> TaskDTO.builder()
                        .id(task.getId())
                        .name(task.getName())
                        .isCompleted(task.isCompleted())
                        .completionPercentage(task.getCompletionPercentage())
                        .build())
                .collect(Collectors.toList());
    }
}
