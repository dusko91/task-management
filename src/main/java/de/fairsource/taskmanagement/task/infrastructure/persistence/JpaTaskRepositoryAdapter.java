package de.fairsource.taskmanagement.task.infrastructure.persistence;

import de.fairsource.taskmanagement.task.domain.Task;
import de.fairsource.taskmanagement.task.domain.TaskRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
class JpaTaskRepositoryAdapter implements TaskRepository {

  private final TaskJpaRepository repository;

  @Override
  public Task save(Task task) {
    var entity = new TaskEntity();
    entity.apply(task);
    return repository.save(entity).toDomain();
  }

  @Override
  public Optional<Task> findById(Long id) {
    return repository.findById(id).map(TaskEntity::toDomain);
  }

  @Override
  public List<Task> findAll() {
    return repository.findAll().stream().map(TaskEntity::toDomain).toList();
  }

  @Override
  public void deleteById(Long id) {
    repository.deleteById(id);
  }
}