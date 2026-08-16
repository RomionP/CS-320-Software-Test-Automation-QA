package test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import appointment.Appointment;
import appointment.AppointmentService;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class AppointmentServiceTest {

    private AppointmentService service;

    private Date futureDate() {
        return new Date(System.currentTimeMillis() + 100000);
    }

    private Date laterFutureDate() {
        return new Date(System.currentTimeMillis() + 200000);
    }

    private Date pastDate() {
        return new Date(System.currentTimeMillis() - 100000);
    }

    @BeforeEach
    void setUp() {
        service = new AppointmentService();
    }

    // ---------- Existing tests ----------

    @Test
    void testAddAppointmentSuccessfully() {
        service.AddAppointment("1", "Dentist checkup", futureDate());

        Appointment appt = service.getAppointment("1");
        assertTrue(appt.getAppointmentId().equals("1"));
        assertTrue(appt.getDescription().equals("Dentist checkup"));
    }

    @Test
    void testAddAppointmentWithDuplicateIdThrows() {
        service.AddAppointment("1", "Dentist checkup", futureDate());

        assertThrows(IllegalArgumentException.class,
                () -> service.AddAppointment("1", "Eye exam", futureDate()));
    }

    @Test
    void testAddAppointmentWithInvalidFieldPropagatesException() {
        // Invalid description (too long) should bubble up from the Appointment constructor
        String longDescription = "a".repeat(51);
        assertThrows(IllegalArgumentException.class,
                () -> service.AddAppointment("1", longDescription, futureDate()));
    }

    @Test
    void testDeleteAppointmentSuccessfully() {
        service.AddAppointment("1", "Dentist checkup", futureDate());
        service.deleteAppointment("1");

        assertNull(service.getAppointment("1"));
    }

    @Test
    void testDeleteNonExistentAppointmentThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> service.deleteAppointment("does-not-exist"));
    }

    @Test
    void testAddMultipleAppointmentsIndependently() {
        service.AddAppointment("1", "Dentist checkup", futureDate());
        service.AddAppointment("2", "Eye exam", futureDate());

        assertTrue(service.getAppointment("1") != null);
        assertTrue(service.getAppointment("2") != null);
    }

    @Test
    void testUpdateAppointmentSuccessfully() {
        Date originalDate = futureDate();
        Date newDate = laterFutureDate();
        service.AddAppointment("1", "Old description", originalDate);

        service.updateAppointment("1", "New description", newDate);

        Appointment updated = service.getAppointment("1");
        assertTrue(updated.getDescription().equals("New description"));
        assertTrue(updated.getAppointmentDate().compareTo(newDate) == 0);
        // ID must remain unchanged
        assertTrue(updated.getAppointmentId().equals("1"));
    }

    @Test
    void testUpdateNonExistentAppointmentThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> service.updateAppointment("does-not-exist", "New description", futureDate()));
    }

    @Test
    void testUpdateAppointmentWithInvalidFieldThrowsAndLeavesOriginalIntact() {
        service.AddAppointment("1", "Original description", futureDate());
        String longDescription = "a".repeat(51);

        assertThrows(IllegalArgumentException.class,
                () -> service.updateAppointment("1", longDescription, futureDate()));

        // Original appointment should be untouched since the update failed validation
        Appointment original = service.getAppointment("1");
        assertTrue(original.getDescription().equals("Original description"));
    }

    @Test
    void testUpdateAppointmentWithPastDateThrowsAndLeavesOriginalIntact() {
        Date originalDate = futureDate();
        service.AddAppointment("1", "Original description", originalDate);
        Date past = pastDate();

        assertThrows(IllegalArgumentException.class,
                () -> service.updateAppointment("1", "New description", past));

        Appointment original = service.getAppointment("1");
        assertTrue(original.getAppointmentDate().compareTo(originalDate) == 0);
    }

    @Test
    void testGetAppointmentForUnknownIdReturnsNull() {
        // No appointments added at all -- should safely return null, not throw
        assertNull(service.getAppointment("nonexistent"));
    }

    @Test
    void testDeleteThenReAddSameIdSucceeds() {
        service.AddAppointment("1", "Dentist checkup", futureDate());
        service.deleteAppointment("1");

        // Since the ID was fully removed, adding it again should succeed, not throw
        assertDoesNotThrow(() -> service.AddAppointment("1", "New checkup", futureDate()));
        assertTrue(service.getAppointment("1").getDescription().equals("New checkup"));
    }

    @Test
    void testDeleteOneAppointmentDoesNotAffectAnother() {
        service.AddAppointment("1", "Dentist checkup", futureDate());
        service.AddAppointment("2", "Eye exam", futureDate());

        service.deleteAppointment("1");

        assertNull(service.getAppointment("1"));
        assertTrue(service.getAppointment("2") != null);
    }

    // ---------- Boundary / edge case coverage ----------

    @Test
    void testAddAppointmentWithDescriptionAtMaxLengthSucceeds() {
        String maxLengthDescription = "a".repeat(50);

        assertDoesNotThrow(() -> service.AddAppointment("1", maxLengthDescription, futureDate()));
        assertTrue(service.getAppointment("1").getDescription().equals(maxLengthDescription));
    }

    @Test
    void testAddAppointmentWithIdAtMaxLengthSucceeds() {
        String maxLengthId = "1234567890";

        assertDoesNotThrow(() -> service.AddAppointment(maxLengthId, "Checkup", futureDate()));
        assertTrue(service.getAppointment(maxLengthId) != null);
    }

    @Test
    void testAddAppointmentWithPastDateThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> service.AddAppointment("1", "Dentist checkup", pastDate()));
    }

    @Test
    void testAddAppointmentWithNullDateThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> service.AddAppointment("1", "Dentist checkup", null));
    }

    @Test
    void testAddAppointmentWithNullDescriptionThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> service.AddAppointment("1", null, futureDate()));
    }

    @Test
    void testUpdateAppointmentWithNullDescriptionThrows() {
        service.AddAppointment("1", "Original description", futureDate());

        assertThrows(IllegalArgumentException.class,
                () -> service.updateAppointment("1", null, futureDate()));
    }

    @Test
    void testUpdateAppointmentWithNullDateThrows() {
        service.AddAppointment("1", "Original description", futureDate());

        assertThrows(IllegalArgumentException.class,
                () -> service.updateAppointment("1", "New description", null));
    }

    @Test
    void testUpdateAppointmentDoesNotAffectOtherAppointments() {
        service.AddAppointment("1", "Dentist checkup", futureDate());
        service.AddAppointment("2", "Eye exam", futureDate());

        service.updateAppointment("1", "Updated checkup", laterFutureDate());

        Appointment untouched = service.getAppointment("2");
        assertTrue(untouched.getDescription().equals("Eye exam"));
    }

    @Test
    void testAddAppointmentWithDuplicateIdDoesNotOverwriteOriginal() {
        service.AddAppointment("1", "Original description", futureDate());

        assertThrows(IllegalArgumentException.class,
                () -> service.AddAppointment("1", "Attempted overwrite", futureDate()));

        // The duplicate-add attempt should fail before ever touching the map,
        // so the original appointment must remain exactly as it was
        Appointment original = service.getAppointment("1");
        assertTrue(original.getDescription().equals("Original description"));
    }

    // ---------- Exact exception-message coverage (service-level) ----------

    @Test
    void testAddAppointmentDuplicateIdExceptionMessage() {
        service.AddAppointment("1", "Dentist checkup", futureDate());

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.AddAppointment("1", "Eye exam", futureDate()));

        assertEquals("An appointment with this ID already exists: 1", ex.getMessage());
    }

    @Test
    void testUpdateAppointmentNotFoundExceptionMessage() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.updateAppointment("does-not-exist", "New description", futureDate()));

        assertEquals("No appointment found with this ID: does-not-exist", ex.getMessage());
    }

    @Test
    void testDeleteAppointmentNotFoundExceptionMessage() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.deleteAppointment("does-not-exist"));

        assertEquals("No appointment found with this ID: does-not-exist", ex.getMessage());
    }

    // ---------- Null-id behavior ----------
    // appointments is backed by ConcurrentHashMap, which throws
    // NullPointerException (not IllegalArgumentException) for null keys on
    // containsKey/get/remove. These document that actual behavior -- they
    // are NOT a deliberate business rule, since AppointmentService has no
    // explicit null-id check before touching the map.

    @Test
    void testAddAppointmentWithNullIdThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> service.AddAppointment(null, "Dentist checkup", futureDate()));
    }

    @Test
    void testUpdateAppointmentWithNullIdThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> service.updateAppointment(null, "New description", futureDate()));
    }

    @Test
    void testDeleteAppointmentWithNullIdThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> service.deleteAppointment(null));
    }

    @Test
    void testGetAppointmentWithNullIdThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> service.getAppointment(null));
    }

    // ---------- New: Appointment.ID length branch (previously untested) ----------
    // Only the max-valid-length (10) success case existed before; the
    // "exceeds max length" branch of the ID check was never exercised.

    @Test
    void testAddAppointmentWithIdExceedingMaxLengthThrows() {
        String tooLongId = "12345678901"; // 11 chars

        assertThrows(IllegalArgumentException.class,
                () -> service.AddAppointment(tooLongId, "Checkup", futureDate()));
    }

    @Test
    void testAddAppointmentWithIdExceedingMaxLengthExceptionMessage() {
        String tooLongId = "12345678901"; // 11 chars

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.AddAppointment(tooLongId, "Checkup", futureDate()));

        assertEquals("Appointment ID cannot be null and must not exceed 10 characters", ex.getMessage());
    }

    @Test
    void testAddAppointmentWithIdExceedingMaxLengthDoesNotAddToService() {
        String tooLongId = "12345678901"; // 11 chars

        assertThrows(IllegalArgumentException.class,
                () -> service.AddAppointment(tooLongId, "Checkup", futureDate()));

        assertNull(service.getAppointment(tooLongId));
    }

    // ---------- New: empty-string fields ----------
    // Appointment only rejects null id/description, not empty strings, so
    // empty strings are actually valid input -- this documents that.

    @Test
    void testAddAppointmentWithEmptyIdSucceeds() {
        assertDoesNotThrow(() -> service.AddAppointment("", "Checkup", futureDate()));
        assertTrue(service.getAppointment("").getAppointmentId().equals(""));
    }

    @Test
    void testAddAppointmentWithEmptyDescriptionSucceeds() {
        assertDoesNotThrow(() -> service.AddAppointment("1", "", futureDate()));
        assertTrue(service.getAppointment("1").getDescription().equals(""));
    }

    @Test
    void testUpdateAppointmentWithEmptyDescriptionSucceeds() {
        service.AddAppointment("1", "Original description", futureDate());

        assertDoesNotThrow(() -> service.updateAppointment("1", "", futureDate()));
        assertTrue(service.getAppointment("1").getDescription().equals(""));
    }

    // ---------- New: exact exception messages for remaining Appointment checks ----------

    @Test
    void testAddAppointmentWithNullDateExceptionMessage() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.AddAppointment("1", "Checkup", null));

        assertEquals("Appointment date cannot be null", ex.getMessage());
    }

    @Test
    void testAddAppointmentWithPastDateExceptionMessage() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.AddAppointment("1", "Checkup", pastDate()));

        assertEquals("Appointment date cannot be in the past", ex.getMessage());
    }

    @Test
    void testAddAppointmentWithInvalidDescriptionExceptionMessage() {
        String longDescription = "a".repeat(51);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.AddAppointment("1", longDescription, futureDate()));

        assertEquals("Appointment Description cannot be null and must not exceed 50 characters", ex.getMessage());
    }

    @Test
    void testUpdateAppointmentWithPastDateExceptionMessage() {
        service.AddAppointment("1", "Original description", futureDate());

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.updateAppointment("1", "New description", pastDate()));

        assertEquals("Appointment date cannot be in the past", ex.getMessage());
    }

    // ----------  constructor validation ORDER (branch coverage) ----------

    @Test
    void testIdCheckTakesPrecedenceOverNullDate() {
        String tooLongId = "12345678901"; // 11 chars, also passing a null date

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.AddAppointment(tooLongId, "Checkup", null));

        assertEquals("Appointment ID cannot be null and must not exceed 10 characters", ex.getMessage());
    }

    @Test
    void testIdCheckTakesPrecedenceOverInvalidDescription() {
        String tooLongId = "12345678901"; // 11 chars
        String longDescription = "a".repeat(51);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.AddAppointment(tooLongId, longDescription, futureDate()));

        assertEquals("Appointment ID cannot be null and must not exceed 10 characters", ex.getMessage());
    }

    @Test
    void testNullDateCheckTakesPrecedenceOverInvalidDescription() {
        String longDescription = "a".repeat(51);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.AddAppointment("1", longDescription, null));

        assertEquals("Appointment date cannot be null", ex.getMessage());
    }

    @Test
    void testPastDateCheckTakesPrecedenceOverInvalidDescription() {
        String longDescription = "a".repeat(51);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.AddAppointment("1", longDescription, pastDate()));

        assertEquals("Appointment date cannot be in the past", ex.getMessage());
    }

    // ---------- New: service-level check ORDER ----------

    @Test
    void testAddAppointmentDuplicateIdCheckTakesPrecedenceOverInvalidDescription() {
        service.AddAppointment("1", "Original description", futureDate());
        String longDescription = "a".repeat(51);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.AddAppointment("1", longDescription, futureDate()));

        assertEquals("An appointment with this ID already exists: 1", ex.getMessage());
    }

    @Test
    void testAddAppointmentDuplicateIdCheckTakesPrecedenceOverPastDate() {
        service.AddAppointment("1", "Original description", futureDate());

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.AddAppointment("1", "Eye exam", pastDate()));

        assertEquals("An appointment with this ID already exists: 1", ex.getMessage());
    }



    @Test
    void testUpdateAppointmentTwiceAppliesLatestValues() {
        service.AddAppointment("1", "First description", futureDate());
        service.updateAppointment("1", "Second description", laterFutureDate());
        Date thirdDate = new Date(System.currentTimeMillis() + 300000);
        service.updateAppointment("1", "Third description", thirdDate);

        Appointment result = service.getAppointment("1");
        assertTrue(result.getDescription().equals("Third description"));
        assertTrue(result.getAppointmentDate().compareTo(thirdDate) == 0);
    }

    @Test
    void testUpdateCanReuseValuesFromAnotherAppointment() {
        // Non-ID fields don't need to be unique across appointments
        Date sharedDate = futureDate();
        service.AddAppointment("1", "Shared description", sharedDate);
        service.AddAppointment("2", "Other description", laterFutureDate());

        assertDoesNotThrow(() -> service.updateAppointment("2", "Shared description", sharedDate));

        Appointment appt2 = service.getAppointment("2");
        assertTrue(appt2.getDescription().equals("Shared description"));
        assertTrue(appt2.getAppointmentDate().compareTo(sharedDate) == 0);
    }

    @Test
    void testAddUpdateDeleteReAddSequenceMaintainsCorrectState() {
        service.AddAppointment("1", "Dentist checkup", futureDate());
        service.AddAppointment("2", "Eye exam", futureDate());

        service.updateAppointment("1", "Updated checkup", laterFutureDate());
        service.deleteAppointment("2");

        assertDoesNotThrow(() -> service.AddAppointment("2", "New eye exam", futureDate()));

        assertTrue(service.getAppointment("1").getDescription().equals("Updated checkup"));
        assertTrue(service.getAppointment("2").getDescription().equals("New eye exam"));
    }

    // ---------- mutation-catching tests ----------

    @Test
    void testAppointmentsAreNotSharedAcrossServiceInstances() {
        AppointmentService otherService = new AppointmentService();

        service.AddAppointment("1", "Dentist checkup", futureDate());

        // A second, independent service must not see the first one's data
        assertNull(otherService.getAppointment("1"));

        otherService.AddAppointment("1", "Different appointment", futureDate());

        // And appointments with the same ID in different instances must not collide
        assertTrue(service.getAppointment("1").getDescription().equals("Dentist checkup"));
        assertTrue(otherService.getAppointment("1").getDescription().equals("Different appointment"));
    }

    @Test
    void testUpdateAppointmentReplacesStoredObjectReference() {
        service.AddAppointment("1", "Original description", futureDate());
        Appointment original = service.getAppointment("1");

        service.updateAppointment("1", "New description", laterFutureDate());
        Appointment updated = service.getAppointment("1");

        // update() should store a brand-new Appointment, not mutate the old one in place
        assertNotSame(original, updated);
        // and the old reference's own fields must remain exactly as they were
        assertTrue(original.getDescription().equals("Original description"));
    }
}