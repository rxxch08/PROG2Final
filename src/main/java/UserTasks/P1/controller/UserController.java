package UserTasks.P1.controller;

import UserTasks.P1.dto.TaskDTO;
import UserTasks.P1.model.Step;
import UserTasks.P1.model.User;
import UserTasks.P1.service.StepService;
import UserTasks.P1.service.TaskService;
import UserTasks.P1.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    private final UserService userService;
    private final TaskService taskService;
    private final StepService stepService;

    // Constructeur explicite pour l'injection Spring (remplace @AllArgsConstructor si Lombok ne compile pas)
    public UserController(UserService userService, TaskService taskService, StepService stepService) {
        this.userService = userService;
        this.taskService = taskService;
        this.stepService = stepService;
    }

    // POST /users
    @PostMapping("/users")
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    // GET /users/{id}/tasks
    @GetMapping("/users/{id}/tasks")
    public List<TaskDTO> getTasksByUserId(@PathVariable String id) {
        return taskService.getTasksByUserId(id);
    }

    // GET /users/{userId}/tasks/{taskId}/steps?isCompleted=true|false
    @GetMapping("/users/{userId}/tasks/{taskId}/steps")
    public List<Step> getAllStepsByTaskIdAndUserId(
            @PathVariable String userId,
            @PathVariable String taskId,
            @RequestParam(required = false) Boolean isCompleted
    ) {
        return stepService.getAllByTaskIdAndUserId(userId, taskId, isCompleted);
    }
}