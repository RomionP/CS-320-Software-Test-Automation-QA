package Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import Task.Task;

public class TaskTest {

    // ---------- Existing tests ----------

    @Test
    public void testCreateTaskSuccessfully() {
        Task task = new Task("1", "Buy milk", "Get milk from the store");
        assertEquals("1", task.getTaskId());
        assertEquals("Buy milk", task.getName());
        assertEquals("Get milk from the store", task.getDescription());
    }

    @Test
    public void testTaskIdCannotBeNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task(null, "Name", "Description"));
    }

    @Test
    public void testTaskIdCannotExceedMaxLength() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task("12345678901", "Name", "Description")); // 11 chars
    }

    @Test
    public void testTaskIdAtMaxLengthIsValid() {
        Task task = new Task("1234567890", "Name", "Description"); // 10 chars
        assertEquals("1234567890", task.getTaskId());
    }

    @Test
    public void testNameCannotBeNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task("1", null, "Description"));
    }

    @Test
    public void testNameCannotExceedMaxLength() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task("1", "123456789012345678901", "Description")); // 21 chars
    }

    @Test
    public void testNameAtMaxLengthIsValid() {
        Task task = new Task("1", "12345678901234567890", "Description"); // 20 chars
        assertEquals("12345678901234567890", task.getName());
    }

    @Test
    public void testDescriptionCannotBeNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task("1", "Name", null));
    }

    @Test
    public void testDescriptionCannotExceedMaxLength() {
        String tooLong = "1".repeat(51); // 51 chars
        assertThrows(IllegalArgumentException.class,
                () -> new Task("1", "Name", tooLong));
    }

    @Test
    public void testDescriptionAtMaxLengthIsValid() {
        String maxLength = "1".repeat(50); // 50 chars
        Task task = new Task("1", "Name", maxLength);
        assertEquals(maxLength, task.getDescription());
    }

    @Test
    public void testSetNameUpdatesSuccessfully() {
        Task task = new Task("1", "Old Name", "Description");
        task.setName("New Name");
        assertEquals("New Name", task.getName());
    }

    @Test
    public void testSetNameRejectsInvalidValue() {
        Task task = new Task("1", "Old Name", "Description");
        assertThrows(IllegalArgumentException.class,
                () -> task.setName("123456789012345678901")); // 21 chars
    }

    @Test
    public void testSetNameRejectsNull() {
        Task task = new Task("1", "Old Name", "Description");
        assertThrows(IllegalArgumentException.class, () -> task.setName(null));
    }

    @Test
    public void testSetNameAtMaxLengthIsValid() {
        Task task = new Task("1", "Old Name", "Description");
        task.setName("12345678901234567890"); // 20 chars
        assertEquals("12345678901234567890", task.getName());
    }

    @Test
    public void testSetDescriptionUpdatesSuccessfully() {
        Task task = new Task("1", "Name", "Old Description");
        task.setDescription("New Description");
        assertEquals("New Description", task.getDescription());
    }

    @Test
    public void testSetDescriptionRejectsInvalidValue() {
        Task task = new Task("1", "Name", "Old Description");
        String tooLong = "1".repeat(51);
        assertThrows(IllegalArgumentException.class,
                () -> task.setDescription(tooLong));
    }

    @Test
    public void testSetDescriptionRejectsNull() {
        Task task = new Task("1", "Name", "Old Description");
        assertThrows(IllegalArgumentException.class, () -> task.setDescription(null));
    }

    @Test
    public void testSetDescriptionAtMaxLengthIsValid() {
        Task task = new Task("1", "Name", "Old Description");
        String maxLength = "1".repeat(50);
        task.setDescription(maxLength);
        assertEquals(maxLength, task.getDescription());
    }

    @Test
    public void testTaskIdMinimalLengthIsValid() {
        Task task = new Task("1", "Name", "Description"); // single-character ID
        assertEquals("1", task.getTaskId());
    }

    // ---------- Added: empty-string boundary coverage ----------
    // The source has no minimum-length / non-blank check anywhere -- only
    // null and "too long" are rejected. These tests confirm and document
    // that empty strings currently pass validation. If that's not the
    // intended behavior, these are exactly the tests that would need to
    // start throwing once a non-blank check is added.

    @Test
    public void testTaskIdEmptyStringIsCurrentlyValid() {
        Task task = new Task("", "Name", "Description");
        assertEquals("", task.getTaskId());
    }

    @Test
    public void testNameEmptyStringIsCurrentlyValid() {
        Task task = new Task("1", "", "Description");
        assertEquals("", task.getName());
    }

    @Test
    public void testDescriptionEmptyStringIsCurrentlyValid() {
        Task task = new Task("1", "Name", "");
        assertEquals("", task.getDescription());
    }

    @Test
    public void testSetNameEmptyStringIsCurrentlyValid() {
        Task task = new Task("1", "Old Name", "Description");
        task.setName("");
        assertEquals("", task.getName());
    }

    @Test
    public void testSetDescriptionEmptyStringIsCurrentlyValid() {
        Task task = new Task("1", "Name", "Old Description");
        task.setDescription("");
        assertEquals("", task.getDescription());
    }

    // ---------- Added: state-consistency-on-failure coverage ----------
    // Confirms a rejected setter call leaves the object's existing state
    // untouched, not just that it throws.

    @Test
    public void testSetNameRejectsInvalidValueLeavesOriginalNameIntact() {
        Task task = new Task("1", "Old Name", "Description");

        assertThrows(IllegalArgumentException.class,
                () -> task.setName("123456789012345678901")); // 21 chars

        assertEquals("Old Name", task.getName());
    }

    @Test
    public void testSetNameRejectsNullLeavesOriginalNameIntact() {
        Task task = new Task("1", "Old Name", "Description");

        assertThrows(IllegalArgumentException.class, () -> task.setName(null));

        assertEquals("Old Name", task.getName());
    }

    @Test
    public void testSetDescriptionRejectsInvalidValueLeavesOriginalDescriptionIntact() {
        Task task = new Task("1", "Name", "Old Description");
        String tooLong = "1".repeat(51);

        assertThrows(IllegalArgumentException.class,
                () -> task.setDescription(tooLong));

        assertEquals("Old Description", task.getDescription());
    }

    @Test
    public void testSetDescriptionRejectsNullLeavesOriginalDescriptionIntact() {
        Task task = new Task("1", "Name", "Old Description");

        assertThrows(IllegalArgumentException.class, () -> task.setDescription(null));

        assertEquals("Old Description", task.getDescription());
    }

    // ---------- Added: immutability and independence coverage ----------

    @Test
    public void testTaskIdRemainsUnchangedAfterSetName() {
        Task task = new Task("1", "Old Name", "Description");
        task.setName("New Name");
        assertEquals("1", task.getTaskId());
    }

    @Test
    public void testTaskIdRemainsUnchangedAfterSetDescription() {
        Task task = new Task("1", "Name", "Old Description");
        task.setDescription("New Description");
        assertEquals("1", task.getTaskId());
    }

    @Test
    public void testSetNameDoesNotAffectDescription() {
        Task task = new Task("1", "Old Name", "Description");
        task.setName("New Name");
        assertEquals("Description", task.getDescription());
    }

    @Test
    public void testSetDescriptionDoesNotAffectName() {
        Task task = new Task("1", "Name", "Old Description");
        task.setDescription("New Description");
        assertEquals("Name", task.getName());
    }

    // ---------- Added: exception message coverage ----------
    // Pins down the exact validation messages so a future refactor can't
    // silently change or drop them without a test failing.

    @Test
    public void testTaskIdNullExceptionMessage() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new Task(null, "Name", "Description"));
        assertEquals("Task ID cannot be null.", ex.getMessage());
    }

    @Test
    public void testTaskIdTooLongExceptionMessage() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new Task("12345678901", "Name", "Description"));
        assertEquals("Task ID cannot be longer than 10 characters.", ex.getMessage());
    }

    @Test
    public void testNameNullExceptionMessage() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new Task("1", null, "Description"));
        assertEquals("Name cannot be null.", ex.getMessage());
    }

    @Test
    public void testNameTooLongExceptionMessage() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new Task("1", "123456789012345678901", "Description"));
        assertEquals("Name cannot be longer than 20 characters.", ex.getMessage());
    }

    @Test
    public void testDescriptionNullExceptionMessage() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new Task("1", "Name", null));
        assertEquals("Description cannot be null.", ex.getMessage());
    }

    @Test
    public void testDescriptionTooLongExceptionMessage() {
        String tooLong = "1".repeat(51);
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new Task("1", "Name", tooLong));
        assertEquals("Description cannot be longer than 50 characters.", ex.getMessage());
    }
}