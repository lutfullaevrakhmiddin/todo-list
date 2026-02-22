package controller;

import enums.TaskStatus;
import model.Task;
import service.TaskService;
import java.util.List;
import java.util.Scanner;

public class TaskController {
    private final TaskService service;
    private final Scanner scanner = new Scanner(System.in);

    public TaskController(TaskService service) {
        this.service = service;
    }

    public void run() {
        while (true) {
            printMenu();
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1 -> addTask();
                case 2 -> listTasks();
                case 3 -> updateTitle();
                case 4 -> updateStatus();
                case 5 -> deleteTask();
                case 0 -> {
                    System.out.println("Xayr!");
                    return;
                }
                default -> System.out.println("Noto'g'ri tanlov!");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n===== TODO LIST =====");
        System.out.println("1. Task qo'shish");
        System.out.println("2. Barcha tasklarni ko'rish");
        System.out.println("3. Task nomini o'zgartirish");
        System.out.println("4. Task statusini o'zgartirish");
        System.out.println("5. Task o'chirish");
        System.out.println("0. Chiqish");
        System.out.print("Tanlov: ");
    }

    private void addTask() {
        System.out.print("Task nomi: ");
        String title = scanner.nextLine();
        service.addTask(title);
        System.out.println("Task qo'shildi!");
    }

    private void listTasks() {
        List<Task> tasks = service.getAllTasks();
        if (tasks.isEmpty()) {
            System.out.println("Tasklar yo'q!");
        } else {
            tasks.forEach(System.out::println);
        }
    }

    private void updateTitle() {
        System.out.print("Task ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Yangi nom: ");
        String title = scanner.nextLine();
        service.updateTaskTitle(id, title);
        System.out.println("Yangilandi!");
    }

    private void updateStatus() {
        System.out.print("Task ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.println("Status tanlang: 1-PENDING, 2-IN_PROGRESS, 3-DONE");
        int s = Integer.parseInt(scanner.nextLine());
        TaskStatus status = switch (s) {
            case 1 -> TaskStatus.PENDING;
            case 2 -> TaskStatus.IN_PROGRESS;
            case 3 -> TaskStatus.DONE;
            default -> TaskStatus.PENDING;
        };
        service.updateTaskStatus(id, status);
        System.out.println("Status yangilandi!");
    }

    private void deleteTask() {
        System.out.print("Task ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        service.deleteTask(id);
        System.out.println("O'chirildi!");
    }
}