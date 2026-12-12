package com.example.todolist.task;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository){
        this.repository = repository;
    }

    public Task create(String title){
        return repository.save(new Task(title));
    }

    public List<Task> getAll(TaskStatus status){
        if (status == null){
            return repository.findAll();
        }
        return repository.findByStatus(status);
    }

    public Task getById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    public Task update(Long id, String title, TaskStatus status){
        Task task = getById(id);
        if (title != null){
            task.setTitle(title);
        }
        if (status != null){
            task.setStatus(status);
        }
        return repository.save(task);
    }

    public void delete(Long id){
        repository.deleteById(id);
    }
}
