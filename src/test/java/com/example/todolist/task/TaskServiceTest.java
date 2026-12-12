package com.example.todolist.task;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository repository;

    @InjectMocks
    private TaskService service;

    @Test
    void create_setsDefaultStatus() {
        Task task = new Task("Test");
        when(repository.save(any(Task.class))).thenReturn(task);

        Task result = service.create("Test");

        assertThat(result.getTitle()).isEqualTo("Test");
        assertThat(result.getStatus()).isEqualTo(TaskStatus.TODO);
        verify(repository).save(any(Task.class));
    }

    @Test
    void getById_returnsTask_whenFound() {
        Task task = new Task("Found");
        task.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(task));

        Task result = service.getById(1L);

        assertThat(result.getTitle()).isEqualTo("Found");
    }

    @Test
    void getById_throws_whenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getById(99L))
                .isInstanceOf(TaskNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    void update_changesOnlyProvidedFields() {
        Task task = new Task("Old");
        task.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(task));
        when(repository.save(any(Task.class))).thenAnswer(inv -> inv.getArgument(0));

        Task result = service.update(1L, null, TaskStatus.DONE);

        assertThat(result.getTitle()).isEqualTo("Old");
        assertThat(result.getStatus()).isEqualTo(TaskStatus.DONE);
    }

    @Test
    void delete_delegatesToRepository() {
        service.delete(1L);

        verify(repository).deleteById(1L);
    }
}