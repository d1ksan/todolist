package com.example.todolist.task.dto;

import com.example.todolist.task.TaskStatus;
import jakarta.validation.constraints.Size;

public record UpdateTaskRequest(
        @Size(max = 200)
        String title,
        TaskStatus status) {
}
