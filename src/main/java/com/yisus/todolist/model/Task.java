package com.yisus.todolist.model;

// Estas anotaciones son de JPA (la tecnología que conecta Java con la base de datos)
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

@Entity // Le dice a Spring que esta clase es una tabla en la base de datos
public class Task {

    @Id // Este campo es la clave primaria (PRIMARY KEY)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // El id se genera automáticamente (AUTO_INCREMENT)
    private int id;

    @NotBlank(message = "El título no puede estar vacío") // Este campo no puede estar vacío
    @Size(min = 3, max = 100, message = "El título debe tener entre 3 y 100 caracteres")
    private String title;
    @Size(max = 255, message = "La descripción no puede tener más de 255 caracteres")
    private String description;
    private boolean completed;
    private LocalDateTime createdAt;

    // 🔴 Constructor vacío obligatorio para JPA
    public Task() {
    }

    // 🟢 Constructor sin id (porque el id lo genera la base de datos)
    public Task(String title, String description, boolean completed) {
        this.title = title;
        this.description = description;
        this.completed = completed;
    }

    //Getters y Setters

    // Getter del id (no solemos usar setter del id porque es autogenerado)
    public int getId() {
        return id;
    }

    // ⚠️ Normalmente NO se usa setter para id, pero lo dejamos por ahora
    public void setId(int id) {
        this.id = id;
    }

    // Getters y setters normales
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}