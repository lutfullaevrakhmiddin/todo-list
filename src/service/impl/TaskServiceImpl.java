package service.impl;

import enums.TaskStatus;
import model.Task;
import repository.TaskRepository;
import service.TaskService;
import java.util.List;

public class TaskServiceImpl implements TaskService {
    private final TaskRepository repository;
    private int idCounter = 1;

    public TaskServiceImpl(TaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public void addTask(String title) {
        Task task = new Task(idCounter++, title);
        repository.save(task);
    }

    @Override
    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    @Override
    public Task getTaskById(int id) {
        return repository.findById(id);
    }

    @Override
    public void updateTaskTitle(int id, String newTitle) {
        Task task = repository.findById(id);
        if (task != null) {
            task.setTitle(newTitle);
            repository.update(task);
        }
    }

    @Override
    public void updateTaskStatus(int id, TaskStatus status) {
        Task task = repository.findById(id);
        if (task != null) {
            task.setStatus(status);
            repository.update(task);
        }
    }

    @Override
    public void deleteTask(int id) {
        repository.delete(id);
    }
}