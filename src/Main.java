import controller.TaskController;
import repository.impl.TaskRepositoryImpl;
import service.impl.TaskServiceImpl;

public class Main {
    public static void main(String[] args) {
        TaskController controller = new TaskController(
                new TaskServiceImpl(
                        new TaskRepositoryImpl()
                )
        );
        controller.run();
    }
}