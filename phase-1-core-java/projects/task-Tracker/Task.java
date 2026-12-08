public class Task {
//This is your data model. It represents one task.
// It knows nothing about the console, the menu, or other tasks.
// Its only job is to hold data and describe itself.
    public enum Priority {LOW, MEDIUM, HIGH};

    private static int nextId = 1000;

    private final int  id;
    private String title;
    private String description;
    private boolean completed;
    private Priority priority;

    public Task(String title, String description,Priority priority) {
        this.id = ++nextId;
        this.title = title;
        this.description = description;
        this.completed = false;
        this.priority = priority;
    }
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public Priority getPriority() {
        return priority;
    }

    public void markComplete()
    {
        this.completed = true;
    }

    @Override
    public String toString() {
        return String.format("[%d] %-20s | %-6s | %s | %s",
                id,title,priority,(completed ? "DONE" : "OPEN"),description);
    }
}
