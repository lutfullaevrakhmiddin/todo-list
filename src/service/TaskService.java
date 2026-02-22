package service;

import model.Task;
import enums.TaskStatus;
import java.util.List;

public interface TaskService {
    void addTask(String title);
    List<Task> getAllTasks();
    Task getTaskById(int id);
    void updateTaskTitle(int id, String newTitle);
    void updateTaskStatus(int id, TaskStatus status);
    void deleteTask(int id);
}
