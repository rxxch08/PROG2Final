package UserTasks.P1.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tasks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @OneToMany(mappedBy = "task", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Step> steps = new ArrayList<>();

    public boolean isCompleted() {
        if (steps == null || steps.isEmpty()) {
            return false;
        }
        return steps.stream().allMatch(Step::isCompleted);
    }

    public float getCompletionPercentage() {
        if (steps == null || steps.isEmpty()) {
            return 0.0f;
        }
        long completedCount = steps.stream().filter(Step::isCompleted).count();
        return ((float) completedCount / steps.size()) * 100;
    }
}