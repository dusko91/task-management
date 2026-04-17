package de.fairsource.taskmanagement.task.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;

import org.junit.jupiter.api.Test;

class TaskTest {

  @Test
  void create_setsInitialState() {
    // when
    var task = Task.create("Buy milk", TaskPriority.NORMAL);

    // then
    assertThat(task.getName()).isEqualTo("Buy milk");
    assertThat(task.getPriority()).isEqualTo(TaskPriority.NORMAL);
    assertThat(task.isDone()).isFalse();
    assertThat(task.getId()).isNull();
    assertThat(task.getCreated()).isNotNull();
  }

  @Test
  void create_rejectsNullName() {
    // when / then
    assertThatNullPointerException().isThrownBy(() -> Task.create(null, TaskPriority.NORMAL));
  }

  @Test
  void create_rejectsNullPriority() {
    // when / then
    assertThatNullPointerException().isThrownBy(() -> Task.create("Buy milk", null));
  }

  @Test
  void rename_updatesName() {
    // given
    var task = Task.create("Old name", TaskPriority.LOW);

    // when
    task.rename("New name");

    // then
    assertThat(task.getName()).isEqualTo("New name");
  }

  @Test
  void rename_rejectsNullName() {
    // given
    var task = Task.create("Buy milk", TaskPriority.NORMAL);

    // when / then
    assertThatNullPointerException().isThrownBy(() -> task.rename(null));
  }

  @Test
  void complete_setsTaskDone() {
    var task = Task.create("Buy milk", TaskPriority.NORMAL);

    task.complete();

    assertThat(task.isDone()).isTrue();
  }

  @Test
  void reopen_setsTaskNotDone() {
    var task = Task.create("Buy milk", TaskPriority.NORMAL);
    task.complete();

    task.reopen();

    assertThat(task.isDone()).isFalse();
  }

  @Test
  void changePriority_updatesPriority() {
    // given
    var task = Task.create("Buy milk", TaskPriority.NORMAL);

    // when
    task.changePriority(TaskPriority.URGENT);

    // then
    assertThat(task.getPriority()).isEqualTo(TaskPriority.URGENT);
  }

  @Test
  void changePriority_rejectsNullPriority() {
    // given
    var task = Task.create("Buy milk", TaskPriority.NORMAL);

    // when / then
    assertThatNullPointerException().isThrownBy(() -> task.changePriority(null));
  }
}
