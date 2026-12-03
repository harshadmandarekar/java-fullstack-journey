package Emp;

import java.util.ArrayList;
import java.util.List;

class TaskManager {

private final List<Task> list = new ArrayList<>();

public void addTask(Task task)
{
    list.add(task);
    System.out.println("Task added successfully");
}
    public void removeTask(int id)
    {
       boolean remove = list.removeIf(task -> task.getId() == id);
       if(remove) {
           System.out.println("Task removed successfully");
       }else
           System.out.println("Task not found");
    }
    public void printAllTasks(){
        System.out.println("\n========== ALL TASKS ==========");
    for(Task task : list)
        System.out.println(task);
    }
    public void printIncompleteTasks(){
        System.out.println("\n====== INCOMPLETE TASKS ======");
    for(Task task : list)
    {
        if(!task.isCompleted())
        {
            System.out.println(task);
        }
    }
    }
}