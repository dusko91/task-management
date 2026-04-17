package de.fairsource.taskmanagement.task.infrastructure.rest;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import de.fairsource.taskmanagement.task.application.TaskService;
import de.fairsource.taskmanagement.task.domain.Task;
import de.fairsource.taskmanagement.task.domain.TaskNotFoundException;
import de.fairsource.taskmanagement.task.domain.TaskPriority;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(TasksController.class)
class TasksControllerTest {

  @Autowired MockMvc mvc;

  @MockitoBean TaskService taskService;

  @Test
  void getAll_returnsTasks() throws Exception {
    // given
    when(taskService.all()).thenReturn(List.of());

    // when / then
    mvc.perform(get("/api/v1/tasks"))
        .andExpect(status().isOk())
        .andExpect(content().contentType(MediaType.APPLICATION_JSON))
        .andExpect(jsonPath("$").isArray());
  }

  @Test
  void create_returnsCreatedTask() throws Exception {
    // given
    when(taskService.create(any(), any())).thenReturn(Task.create("Buy milk", TaskPriority.NORMAL));

    // when / then
    mvc.perform(
            post("/api/v1/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                    """
                                {"name": "Buy milk", "priority": "NORMAL"}
                                """))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.name").value("Buy milk"));
  }

  @Test
  void setDone_returnsUpdatedTask() throws Exception {
    // given
    var task = Task.create("Buy milk", TaskPriority.NORMAL);
    task.complete();
    when(taskService.setDone(anyLong(), any(Boolean.class))).thenReturn(task);

    // when / then
    mvc.perform(
            patch("/api/v1/tasks/1/done")
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                    """
                                {"done": true}
                                """))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.done").value(true));
  }

  @Test
  void rename_returnsUpdatedTask() throws Exception {
    // given
    when(taskService.rename(anyLong(), any()))
        .thenReturn(Task.create("New name", TaskPriority.NORMAL));

    // when / then
    mvc.perform(
            patch("/api/v1/tasks/1/rename")
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                    """
                                {"name": "New name"}
                                """))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.name").value("New name"));
  }

  @Test
  void rename_withBlankName_returnsBadRequest() throws Exception {
    // when / then
    mvc.perform(
            patch("/api/v1/tasks/1/rename")
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                    """
                                {"name": ""}
                                """))
        .andExpect(status().isBadRequest());
  }

  @Test
  void delete_deletesTask() throws Exception {
    // when / then
    mvc.perform(delete("/api/v1/tasks/1")).andExpect(status().isNoContent());

    verify(taskService).delete(1L);
  }

  @Test
  void rename_whenTaskNotFound_returnsNotFound() throws Exception {
    // given
    when(taskService.rename(anyLong(), any())).thenThrow(TaskNotFoundException.class);

    // when / then
    mvc.perform(
            patch("/api/v1/tasks/99/rename")
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                    """
                                {"name": "New name"}
                                """))
        .andExpect(status().isNotFound());
  }
}
