import java.util.List;
import java.util.Scanner;

public class App {

    private static final Scanner scanner = new Scanner(System.in);
    private static final TaskManager manager = new TaskManager();

    public static void main(String[] args) {
        System.out.println("Welcome to Task Tracker");

        while (true) {
            printMenu();
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1 -> addTask();
                case 2 -> listAllTasks();
                case 3 -> completeTask();
                case 4 -> removeTask();
                case 5 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("=== MENU ===");
        System.out.println("1. Add task");
        System.out.println("2. List all tasks");
        System.out.println("3. Mark task complete");
        System.out.println("4. Remove task");
        System.out.println("5. Exit");
    }

    private static void addTask() {
        System.out.print("Title: ");
        String title = scanner.nextLine();

        System.out.print("Description: ");
        String description = scanner.nextLine();

        Task.Priority priority = readPriority();

        Task task = new Task(title, description, priority);
        manager.addTask(task);
        System.out.println("Task added with ID " + task.getId());
    }

    private static Task.Priority readPriority() {
        while (true) {
            System.out.print("Priority (LOW / MEDIUM / HIGH): ");
            String input = scanner.nextLine().trim().toUpperCase();
            try {
                return Task.Priority.valueOf(input);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid priority. Try again.");
            }
        }
    }

    private static void listAllTasks() {
        List<Task> tasks = manager.getAllTasks();
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }
        System.out.println("--- All tasks ---");
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    private static void completeTask() {
        int id = readInt("Task ID to complete: ");
        if (manager.completeTask(id)) {
            System.out.println("Task " + id + " marked complete.");
        } else {
            System.out.println("No task with ID " + id);
        }
    }

    private static void removeTask() {
        int id = readInt("Task ID to remove: ");
        if (manager.removeTask(id)) {
            System.out.println("Task " + id + " removed.");
        } else {
            System.out.println("No task with ID " + id);
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}