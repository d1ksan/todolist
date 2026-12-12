package com.example.todolist.task;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;


@DataJpaTest
public class TaskRepositoryTest {
    @Autowired
    private TaskRepository repository;

    @Test
    void saveAndFindTask(){
        Task task = new Task("Купить молоко");
        Task saved = repository.save(task);
        assertThat(saved.getId()).isNotNull();

        Task found  = repository.findById(saved.getId()).orElseThrow();
        assertThat(found.getTitle()).isEqualTo("Купить молоко");
        assertThat(found.getStatus()).isEqualTo(TaskStatus.TODO);
        assertThat(found.getCreatedAt()).isNotNull();
    }
    @Test
    void deleteTask() {
        Task saved = repository.save(new Task("Убрать комнату"));

        repository.deleteById(saved.getId());

        Optional<Task> found = repository.findById(saved.getId());
        assertThat(found).isEmpty();
    }

}
