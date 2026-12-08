import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TaskManager {

    private final List<Task> tasks = new ArrayList<>();
    private final Map<Integer,Task> taskById = new HashMap<>();

    public void addTask(Task task) {
        tasks.add(task);
        taskById.put(task.getId(), task);
    }
        public Task findByID(int id){
            return taskById.get(id);
        }
        public boolean completeTask(int id){
            Task task = taskById.get(id);
            if(task == null) return false;
            task.markComplete();
            return true;
        }

        public boolean removeTask(int id){
        Task task = taskById.get(id);
        if(task==null) return false;
        tasks.remove(task);
        return true;
        }

        public List<Task> getAllTasks(){
        return tasks;
        }

        public int count(){
        return tasks.size();
        }
    }

