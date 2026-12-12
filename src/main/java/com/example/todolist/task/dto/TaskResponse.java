package com.example.todolist.task.dto;

import com.example.todolist.task.Task;
import com.example.todolist.task.TaskStatus;

import java.time.LocalDateTime;

public record TaskResponse(
        Long id,
        String title,
        TaskStatus status,
        LocalDateTime createdAt,
        LocalDateTime updateAt
) {
    public static  TaskResponse from(Task task){
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getStatus(),
                task.getCreatedAt(),
                task.getUpdatedAt()
        );
    }
}
