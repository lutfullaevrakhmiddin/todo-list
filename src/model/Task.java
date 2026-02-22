package model;

import enums.TaskStatus;
import java.time.LocalDateTime;

public class Task {
    private int id;
    private String title;
    private TaskStatus status;
    private LocalDateTime createdAt;

    public Task(int id, String title) {
        this.id = id;
        this.title = title;
        this.status = TaskStatus.PENDING;
        this.createdAt = LocalDateTime.now();
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public TaskStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setStatus(TaskStatus status) { this.status = status; }
    public void setTitle(String title) { this.title = title; }

    @Override
    public String toString() {
        return String.format("[%d] %s | %s | %s", id, title, status, createdAt.toLocalDate());
    }
}