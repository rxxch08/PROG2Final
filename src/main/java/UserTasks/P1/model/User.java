package UserTasks.P1.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false, unique = true)
    private String userName;

    @OneToMany(mappedBy = "user")
    @Builder.Default
    private List<Task> tasks = new ArrayList<>();

    public List<Task> getUncompletedTasks() {
        if (tasks == null) return List.of();
        return tasks.stream()
                .filter(task -> !task.isCompleted())
                .toList();
    }

    public List<Task> searchTaskByTaskNameOrStepTitle(String query) {
        if (tasks == null || query == null || query.isBlank()) return List.of();
        String lowerQuery = query.toLowerCase();

        return tasks.stream()
                .filter(task ->
                        (task.getName() != null && task.getName().toLowerCase().contains(lowerQuery)) ||
                                (task.getSteps() != null && task.getSteps().stream()
                                        .anyMatch(step -> step.getTitle() != null && step.getTitle().toLowerCase().contains(lowerQuery)))
                )
                .toList();
    }
}