package com.yisus.todolist.service;

import com.yisus.todolist.exception.TaskNotFoundException;
import com.yisus.todolist.model.Task;
import com.yisus.todolist.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    //Save tasks
    public Task save(Task task) {
        task.setCreatedAt(LocalDateTime.now());
        return taskRepository.save(task);
    }
    //Obtain all tasks
    public List<Task> readAllTasks() {
        return taskRepository.findAll();
    }
    //Obtain through Id
    public Task getTaskOrThrow(int id) {
        Optional<Task> result = taskRepository.findById(id);
        if (result.isPresent()) {
            return result.get();
        } else {
            throw new TaskNotFoundException("Task not found");
        }
    }

    //Delete task
    public void deleteTask(int id) {
        taskRepository.deleteById(id);
    }
}
