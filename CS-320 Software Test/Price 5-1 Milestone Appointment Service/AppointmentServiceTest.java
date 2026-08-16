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

    @BeforeEach
    void setUp() {
        service = new AppointmentService();
    }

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
        Date pastDate = new Date(System.currentTimeMillis() - 100000);

        assertThrows(IllegalArgumentException.class,
                () -> service.updateAppointment("1", "New description", pastDate));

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
}