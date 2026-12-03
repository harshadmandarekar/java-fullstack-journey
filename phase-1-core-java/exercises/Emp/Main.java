package Emp;

public class Main {
    public static void main(String[] args) {

        TaskManager manager = new TaskManager();
        Task task1 = new Task( 101,"Learn Java",
                "practicing Oopconcept",
                Task.Priority.HIGH
                );

        Task task2 = new Task( 102,"Learn Spring Boot",
                "Practicing Rest api",

                Task.Priority.LOW
        );

        Task task3 = new Task( 103,"Learn sql",
                "Practicing query",

                Task.Priority.MEDIUM
        );

        manager.addTask(task1);
        manager.addTask(task2);
        manager.addTask(task3);

        task1.markComplete();

        manager.printAllTasks();

        manager.printIncompleteTasks();
    }
}
