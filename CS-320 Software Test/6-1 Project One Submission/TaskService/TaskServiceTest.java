package Test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Task.Task;
import Task.TaskService;

public class TaskServiceTest {

    private TaskService taskService;

    @BeforeEach
    public void setUp() {
        taskService = new TaskService();
    }

    // ---------- Existing tests ----------

    @Test
    public void testAddTaskSuccessfully() {
        Task task = new Task("1", "Name", "Description");
        taskService.addTask(task);
        assertEquals(task, taskService.getTask("1"));
    }

    @Test
    public void testAddTaskRejectsNullTask() {
        assertThrows(IllegalArgumentException.class, () -> taskService.addTask(null));
    }

    @Test
    public void testAddTaskRejectsDuplicateId() {
        Task task1 = new Task("1", "Name", "Description");
        Task task2 = new Task("1", "Other Name", "Other Description");
        taskService.addTask(task1);
        assertThrows(IllegalArgumentException.class, () -> taskService.addTask(task2));
    }

    @Test
    public void testDeleteTaskSuccessfully() {
        Task task = new Task("1", "Name", "Description");
        taskService.addTask(task);
        taskService.deleteTask("1");
        assertNull(taskService.getTask("1"));
    }

    @Test
    public void testDeleteTaskThrowsWhenNotFound() {
        assertThrows(IllegalArgumentException.class, () -> taskService.deleteTask("nonexistent"));
    }

    @Test
    public void testUpdateTaskNameSuccessfully() {
        Task task = new Task("1", "Old Name", "Description");
        taskService.addTask(task);
        taskService.updateTaskName("1", "New Name");
        assertEquals("New Name", taskService.getTask("1").getName());
    }

    @Test
    public void testUpdateTaskNameThrowsWhenNotFound() {
        assertThrows(IllegalArgumentException.class,
                () -> taskService.updateTaskName("nonexistent", "New Name"));
    }

    @Test
    public void testUpdateTaskNameRejectsInvalidValue() {
        Task task = new Task("1", "Old Name", "Description");
        taskService.addTask(task);
        assertThrows(IllegalArgumentException.class,
                () -> taskService.updateTaskName("1", "123456789012345678901")); // 21 chars
    }

    @Test
    public void testUpdateTaskDescriptionSuccessfully() {
        Task task = new Task("1", "Name", "Old Description");
        taskService.addTask(task);
        taskService.updateTaskDescription("1", "New Description");
        assertEquals("New Description", taskService.getTask("1").getDescription());
    }

    @Test
    public void testUpdateTaskDescriptionThrowsWhenNotFound() {
        assertThrows(IllegalArgumentException.class,
                () -> taskService.updateTaskDescription("nonexistent", "New Description"));
    }

    @Test
    public void testUpdateTaskDescriptionRejectsInvalidValue() {
        Task task = new Task("1", "Name", "Old Description");
        taskService.addTask(task);
        String tooLong = "1".repeat(51);
        assertThrows(IllegalArgumentException.class,
                () -> taskService.updateTaskDescription("1", tooLong));
    }

    @Test
    public void testGetTaskReturnsNullWhenNotFound() {
        assertNull(taskService.getTask("nonexistent"));
    }

    @Test
    public void testAddTaskAfterDeleteReusesId() {
        Task task = new Task("1", "Name", "Description");
        taskService.addTask(task);
        taskService.deleteTask("1");

        Task newTask = new Task("1", "New Name", "New Description");
        taskService.addTask(newTask);

        assertEquals(newTask, taskService.getTask("1"));
    }

    @Test
    public void testAddMultipleTasksAndDeleteOneLeavesOthersIntact() {
        Task task1 = new Task("1", "Name1", "Description1");
        Task task2 = new Task("2", "Name2", "Description2");
        taskService.addTask(task1);
        taskService.addTask(task2);

        taskService.deleteTask("1");

        assertNull(taskService.getTask("1"));
        assertEquals(task2, taskService.getTask("2"));
    }

    @Test
    public void testUpdateTaskNameAtMaxLengthIsValid() {
        Task task = new Task("1", "Old Name", "Description");
        taskService.addTask(task);
        taskService.updateTaskName("1", "12345678901234567890"); // 20 chars
        assertEquals("12345678901234567890", taskService.getTask("1").getName());
    }

    @Test
    public void testUpdateTaskDescriptionAtMaxLengthIsValid() {
        Task task = new Task("1", "Name", "Old Description");
        taskService.addTask(task);
        String maxLength = "1".repeat(50);
        taskService.updateTaskDescription("1", maxLength);
        assertEquals(maxLength, taskService.getTask("1").getDescription());
    }

    // ---------- Added: coverage that doesn't depend on unseen TaskService internals ----------

    @Test
    public void testAddTaskWithDuplicateIdDoesNotOverwriteOriginal() {
        Task original = new Task("1", "Original Name", "Original Description");
        Task duplicate = new Task("1", "Duplicate Name", "Duplicate Description");
        taskService.addTask(original);

        assertThrows(IllegalArgumentException.class, () -> taskService.addTask(duplicate));

        // Failed duplicate add should not mutate the stored task
        assertEquals("Original Name", taskService.getTask("1").getName());
        assertEquals("Original Description", taskService.getTask("1").getDescription());
    }

    @Test
    public void testUpdateTaskNameRejectsInvalidValueLeavesOriginalIntact() {
        Task task = new Task("1", "Old Name", "Description");
        taskService.addTask(task);

        assertThrows(IllegalArgumentException.class,
                () -> taskService.updateTaskName("1", "123456789012345678901")); // 21 chars

        assertEquals("Old Name", taskService.getTask("1").getName());
    }

    @Test
    public void testUpdateTaskDescriptionRejectsInvalidValueLeavesOriginalIntact() {
        Task task = new Task("1", "Name", "Old Description");
        taskService.addTask(task);
        String tooLong = "1".repeat(51);

        assertThrows(IllegalArgumentException.class,
                () -> taskService.updateTaskDescription("1", tooLong));

        assertEquals("Old Description", taskService.getTask("1").getDescription());
    }

    @Test
    public void testUpdateTaskNameDoesNotAffectDescription() {
        Task task = new Task("1", "Old Name", "Description");
        taskService.addTask(task);

        taskService.updateTaskName("1", "New Name");

        assertEquals("Description", taskService.getTask("1").getDescription());
    }

    @Test
    public void testUpdateTaskDescriptionDoesNotAffectName() {
        Task task = new Task("1", "Name", "Old Description");
        taskService.addTask(task);

        taskService.updateTaskDescription("1", "New Description");

        assertEquals("Name", taskService.getTask("1").getName());
    }

    @Test
    public void testUpdateTaskNameDoesNotAffectOtherTasks() {
        Task task1 = new Task("1", "Name1", "Description1");
        Task task2 = new Task("2", "Name2", "Description2");
        taskService.addTask(task1);
        taskService.addTask(task2);

        taskService.updateTaskName("1", "Updated Name1");

        assertEquals("Name2", taskService.getTask("2").getName());
    }

    @Test
    public void testDeleteTaskDoesNotAffectDifferentId() {
        Task task1 = new Task("1", "Name1", "Description1");
        Task task2 = new Task("2", "Name2", "Description2");
        taskService.addTask(task1);
        taskService.addTask(task2);

        taskService.deleteTask("2");

        assertEquals(task1, taskService.getTask("1"));
        assertNull(taskService.getTask("2"));
    }

    @Test
    public void testDeleteTaskTwiceThrowsSecondTime() {
        Task task = new Task("1", "Name", "Description");
        taskService.addTask(task);
        taskService.deleteTask("1");

        assertThrows(IllegalArgumentException.class, () -> taskService.deleteTask("1"));
    }

    @Test
    public void testGetTaskOnEmptyServiceReturnsNull() {
        // No tasks added at all -- should behave the same as "not found"
        assertNull(taskService.getTask("1"));
    }

    // ---------- Added: coverage based on Task.java's confirmed permissive validation ----------
    // Task.java has no minimum-length / non-blank check -- only null and
    // "too long" are rejected for taskId, name, and description. These
    // tests confirm that permissiveness is preserved end-to-end through
    // TaskService, since addTask/updateTaskName/updateTaskDescription all
    // delegate validation to Task itself.

    @Test
    public void testAddTaskWithEmptyNameAndDescriptionSucceeds() {
        Task task = new Task("1", "", "");
        assertDoesNotThrow(() -> taskService.addTask(task));
        assertEquals("", taskService.getTask("1").getName());
        assertEquals("", taskService.getTask("1").getDescription());
    }

    @Test
    public void testAddTaskWithEmptyIdSucceedsAndIsRetrievable() {
        Task task = new Task("", "Name", "Description");
        taskService.addTask(task);
        assertEquals(task, taskService.getTask(""));
    }

    @Test
    public void testUpdateTaskNameWithEmptyStringSucceeds() {
        Task task = new Task("1", "Old Name", "Description");
        taskService.addTask(task);

        assertDoesNotThrow(() -> taskService.updateTaskName("1", ""));
        assertEquals("", taskService.getTask("1").getName());
    }

    @Test
    public void testUpdateTaskDescriptionWithEmptyStringSucceeds() {
        Task task = new Task("1", "Name", "Old Description");
        taskService.addTask(task);

        assertDoesNotThrow(() -> taskService.updateTaskDescription("1", ""));
        assertEquals("", taskService.getTask("1").getDescription());
    }
}