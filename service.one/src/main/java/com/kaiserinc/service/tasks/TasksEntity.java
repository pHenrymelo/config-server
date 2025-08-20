package com.kaiserinc.service.tasks;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity(name = "Task")
@Table(name = "Task")
@Data
public class TasksEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String email;
    private String title;
    private LocalDateTime dueDate;
    private boolean notified;

    public String getTitle() {
        return title;
    }

    public String getEmail() {
        return email;
    }

    public void setNotified(boolean b) {
        this.notified = b;
    }

    public TasksEntity(TaskRequest taskRequest) {
        this.email = taskRequest.email();
        this.title = taskRequest.title();
        this.dueDate = taskRequest.dueDate();
        this.notified = taskRequest.notified();
    }

    public TasksEntity() {
    }
}
