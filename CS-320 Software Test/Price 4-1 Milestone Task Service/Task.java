package Task;

/**
 * Task class represents a single task with an immutable, unique task ID
 * and updatable name and description fields.
 *
 * Field constraints:
 *  - taskId:      required, non-null, max length 10, NOT updatable after creation
 *  - name:        required, non-null, max length 20, updatable
 *  - description: required, non-null, max length 50, updatable
 */
public class Task {

    private static final int TASK_ID_MAX_LENGTH = 10;
    private static final int NAME_MAX_LENGTH = 20;
    private static final int DESCRIPTION_MAX_LENGTH = 50;

    private final String taskId;
    private String name;
    private String description;

    /**
     * Constructs a new Task.
     *
     * @param taskId      unique identifier for the task (required, <= 10 chars, immutable)
     * @param name        name of the task (required, <= 20 chars)
     * @param description description of the task (required, <= 50 chars)
     * @throws IllegalArgumentException if any field is null or exceeds its max length
     */
    public Task(String taskId, String name, String description) {
        if (taskId == null) {
            throw new IllegalArgumentException("Task ID cannot be null.");
        }
        if (taskId.length() > TASK_ID_MAX_LENGTH) {
            throw new IllegalArgumentException(
                    "Task ID cannot be longer than " + TASK_ID_MAX_LENGTH + " characters.");
        }

        validateName(name);
        validateDescription(description);

        this.taskId = taskId;
        this.name = name;
        this.description = description;
    }

    // ---------- Getters ----------

    public String getTaskId() {
        return taskId;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    // ---------- Setters (taskId intentionally has no setter - it is immutable) ----------

    public void setName(String name) {
        validateName(name);
        this.name = name;
    }

    public void setDescription(String description) {
        validateDescription(description);
        this.description = description;
    }

    // ---------- Private validation helpers ----------

    private static void validateName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Name cannot be null.");
        }
        if (name.length() > NAME_MAX_LENGTH) {
            throw new IllegalArgumentException(
                    "Name cannot be longer than " + NAME_MAX_LENGTH + " characters.");
        }
    }

    private static void validateDescription(String description) {
        if (description == null) {
            throw new IllegalArgumentException("Description cannot be null.");
        }
        if (description.length() > DESCRIPTION_MAX_LENGTH) {
            throw new IllegalArgumentException(
                    "Description cannot be longer than " + DESCRIPTION_MAX_LENGTH + " characters.");
        }
    }
}