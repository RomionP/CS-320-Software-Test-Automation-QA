package test;
import org.junit.jupiter.api.Test;

import appointment.Appointment;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class AppointmentTest {

    private Date futureDate() {
        return new Date(System.currentTimeMillis() + 100000); // 100 seconds in the future
    }

    private Date pastDate() {
        return new Date(System.currentTimeMillis() - 100000); // 100 seconds in the past
    }

    @Test
    void testValidAppointmentCreation() {
        // Appointment date in the future
        Date currentDate = new Date(System.currentTimeMillis());
        Date afterToday = new Date(currentDate.getTime() + 100000);
        Appointment appointment = new Appointment("12345", afterToday, "Description");

        assertTrue(appointment.getAppointmentDate().compareTo(afterToday) == 0);
        assertTrue(appointment.getAppointmentId().equals("12345"));
        assertTrue(appointment.getDescription().equals("Description"));
    }

    @Test
    void testNullAppointmentIdThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Appointment(null, futureDate(), "Checkup"));
    }

    @Test
    void testAppointmentIdTooLongThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Appointment("12345678901", futureDate(), "Checkup")); // 11 chars
    }

    @Test
    void testAppointmentIdMaxLengthAllowed() {
        assertDoesNotThrow(() -> new Appointment("1234567890", futureDate(), "Checkup")); // 10 chars
    }

    @Test
    void testNullAppointmentDateThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Appointment("1", null, "Checkup"));
    }

    @Test
    void testPastAppointmentDateThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Appointment("1", pastDate(), "Checkup"));
    }

    @Test
    void testNullDescriptionThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Appointment("1", futureDate(), null));
    }

    @Test
    void testDescriptionTooLongThrows() {
        String longDescription = "a".repeat(51); // 51 chars
        assertThrows(IllegalArgumentException.class,
                () -> new Appointment("1", futureDate(), longDescription));
    }

    @Test
    void testDescriptionMaxLengthAllowed() {
        String maxDescription = "a".repeat(50); // exactly 50 chars
        assertDoesNotThrow(() -> new Appointment("1", futureDate(), maxDescription));
    }
}