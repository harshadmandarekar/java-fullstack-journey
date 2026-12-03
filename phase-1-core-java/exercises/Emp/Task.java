package Emp;

class Task {
    public enum Priority {LOW, MEDIUM, HIGH};


    private final int id;
    private String title;
    private String description;
    private boolean isCompleted;
   private Priority priority;


    public Task(int id, String title, String description, Priority priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.isCompleted = false;
        this.priority = priority;
    }

    public int getId() {
        return id;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void markComplete(){
        this.isCompleted = true;
    }



    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", isCompleted=" + isCompleted +
                ", priority=" + priority +
                '}';
    }
}