package Task;
import java.util.HashMap;
import java.util.Map;

/**
 * TaskService provides in-memory CRUD-style operations for managing Task
 * objects, keyed by their unique task ID.
 */
public class TaskService {

    // Backed by a HashMap for O(1) add/delete/update/lookup by task ID.
    private final Map<String, Task> tasks = new HashMap<>();

    /**
     * Adds a new task. The task's ID must be unique among existing tasks.
     *
     * @param task the task to add (must not be null)
     * @throws IllegalArgumentException if task is null or a task with the same ID already exists
     */
    public void addTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null.");
        }
        if (tasks.containsKey(task.getTaskId())) {
            throw new IllegalArgumentException(
                    "A task with ID " + task.getTaskId() + " already exists.");
        }
        tasks.put(task.getTaskId(), task);
    }

    /**
     * Deletes the task with the given ID.
     *
     * @param taskId the ID of the task to delete
     * @throws IllegalArgumentException if no task exists with the given ID
     */
    public void deleteTask(String taskId) {
        if (!tasks.containsKey(taskId)) {
            throw new IllegalArgumentException("No task found with ID " + taskId);
        }
        tasks.remove(taskId);
    }

    /**
     * Updates the name of the task with the given ID.
     *
     * @param taskId  the ID of the task to update
     * @param newName the new name (required, <= 20 chars)

     */
    public void updateTaskName(String taskId, String newName) {
        Task task = getTaskOrThrow(taskId);
        task.setName(newName);
    }

    /**
    * Updates the description of the task with the given ID.
*/
    public void updateTaskDescription(String taskId, String newDescription) {
        Task task = getTaskOrThrow(taskId);
        task.setDescription(newDescription);
    }

    /**
     * Retrieves the task with the given ID.
     *
     * @param taskId the ID of the task to retrieve
     * @return the Task, or null if no task with that ID exists
     */
    public Task getTask(String taskId) {
        return tasks.get(taskId);
    }



    private Task getTaskOrThrow(String taskId) {
        Task task = tasks.get(taskId);
        if (task == null) {
            throw new IllegalArgumentException("No task found with ID " + taskId);
        }
        return task;
    }
}