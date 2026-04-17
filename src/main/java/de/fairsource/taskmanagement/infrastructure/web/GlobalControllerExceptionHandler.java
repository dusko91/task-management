package de.fairsource.taskmanagement.infrastructure.web;

import de.fairsource.taskmanagement.task.domain.TaskNotFoundException;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
class GlobalControllerExceptionHandler {

  record ErrorResponse(String message) {}

  @ExceptionHandler(TaskNotFoundException.class)
  @ResponseStatus(HttpStatus.NOT_FOUND)
  public ErrorResponse handleNotFound(TaskNotFoundException ex) {
    log.warn("Task not found: {}", ex.getMessage());
    return new ErrorResponse(ex.getMessage());
  }

  @ExceptionHandler(ConstraintViolationException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public ErrorResponse handleValidation(ConstraintViolationException ex) {
    var violations = ex.getConstraintViolations();
    var message =
        violations.isEmpty() ? "Validation failed" : violations.iterator().next().getMessage();
    log.warn("Constraint violation: {}", message);
    return new ErrorResponse(message);
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public ErrorResponse handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
    var fieldError = ex.getBindingResult().getFieldError();
    var message = fieldError != null ? fieldError.getDefaultMessage() : "Validation failed";
    log.warn("Validation failed: {}", message);
    return new ErrorResponse(message);
  }

  @ExceptionHandler(Exception.class)
  @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
  public ErrorResponse handleUnexpected(Exception ex) {
    log.error("Unexpected error", ex);
    return new ErrorResponse("An unexpected error occurred");
  }
}