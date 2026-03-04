package com.yisus.todolist.controller;

import com.yisus.todolist.model.Task;
import com.yisus.todolist.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

// Indica que esta clase es un controlador REST (los métodos devuelven datos en JSON automáticamente)
@RestController

// Todas las rutas de este controller empezarán por /tasks
@RequestMapping("/tasks")
public class TaskController {

    // Inyección del servicio que contiene la lógica de negocio
    private final TaskService taskService;

    // Constructor para inyección de dependencias (Spring lo resuelve automáticamente)
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // =========================
    // GET /tasks
    // Devuelve la lista de todas las tareas
    // =========================
    @GetMapping
    public List<Task> showTasks() {
        // Simplemente delegamos al service
        return taskService.readAllTasks();
    }

    // =========================
    // POST /tasks
    // Crea una nueva tarea
    // =========================
    @PostMapping
    public Task createTask(@Valid @RequestBody Task task) {
        // @RequestBody convierte automáticamente el JSON del cliente en un objeto Task
        // El save devuelve la entidad persistida (con id generado si es nuevo)
        return taskService.save(task);
    }

    // =========================
    // DELETE /tasks/{id}
    // Elimina una tarea por id
    // =========================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable int id) {

        // getTaskOrThrow:
        // - devuelve la tarea si existe
        // - lanza TaskNotFoundException si no existe (lo captura el GlobalExceptionHandler)
        Task result = taskService.getTaskOrThrow(id);

        // Eliminamos usando el id de la entidad recuperada
        taskService.deleteTask(result.getId());

        // 204 No Content = operación correcta pero sin contenido en la respuesta
        return ResponseEntity.noContent().build();
    }

    // =========================
    // PUT /tasks/{id}
    // Actualiza una tarea existente
    // =========================
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable int id, @RequestBody Task task) {

        // Recuperamos la tarea existente o lanzamos excepción si no existe
        Task existingTask = taskService.getTaskOrThrow(id);

        // Sobrescribimos los campos con los nuevos valores recibidos del cliente
        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setCompleted(task.isCompleted());

        // Guardamos la entidad actualizada
        Task updated = taskService.save(existingTask);

        // 200 OK + body con la tarea actualizada
        updated.setCreatedAt(LocalDateTime.now());
        return ResponseEntity.ok(updated);
    }

    // =========================
    // GET /tasks/{id}
    // Devuelve una tarea concreta por id
    // =========================
    @GetMapping("/{id}")
    public ResponseEntity<Task> showTask(@PathVariable int id) {

        // Si no existe, el service lanzará la excepción y el handler devolverá 404 automáticamente
        Task result = taskService.getTaskOrThrow(id);

        // 200 OK + body con la tarea encontrada
        return ResponseEntity.ok(result);
    }
}