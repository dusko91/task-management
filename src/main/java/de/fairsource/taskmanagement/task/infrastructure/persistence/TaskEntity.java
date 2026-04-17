package de.fairsource.taskmanagement.task.infrastructure.persistence;

import de.fairsource.taskmanagement.task.domain.Task;
import de.fairsource.taskmanagement.task.domain.TaskPriority;
import jakarta.persistence.*;
import java.time.Instant;
import lombok.NoArgsConstructor;

import static lombok.AccessLevel.PROTECTED;

@Entity
@Table(name = "task")
@NoArgsConstructor(access = PROTECTED)
class TaskEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String name;

  @Column(nullable = false)
  private boolean done;

  @Column(nullable = false)
  private Instant created;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private TaskPriority priority;

  void apply(Task task) {
    this.id = task.getId();
    this.name = task.getName();
    this.done = task.isDone();
    this.created = task.getCreated();
    this.priority = task.getPriority();
  }

  Task toDomain() {
    return Task.reconstitute(id, name, done, created, priority);
  }
}
