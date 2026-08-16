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
}