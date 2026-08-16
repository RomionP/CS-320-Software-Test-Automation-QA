package test;
import org.junit.jupiter.api.Test;

import appointment.Appointment;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class AppointmentTest {

    private Date futureDate() {
        return new Date(System.currentTimeMillis() + 100000); // 100 seconds in the future
    }

    private Date laterFutureDate() {
        return new Date(System.currentTimeMillis() + 200000); // 200 seconds in the future
    }

    private Date pastDate() {
        return new Date(System.currentTimeMillis() - 100000); // 100 seconds in the past
    }

    // ---------- Existing tests (renamed App -> Appointment) ----------

    @Test
    void testValidAppointmentCreation() {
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
        Appointment appointment = new Appointment("1234567890", futureDate(), "Checkup"); // 10 chars
        assertEquals("1234567890", appointment.getAppointmentId());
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
        Appointment appointment = new Appointment("1", futureDate(), maxDescription);
        assertEquals(maxDescription, appointment.getDescription());
    }

    // ---------- Added: safe, source-independent coverage ----------

    @Test
    void testAppointmentIdSingleCharacterAllowed() {
        assertDoesNotThrow(() -> new Appointment("1", futureDate(), "Checkup"));
    }

    @Test
    void testDescriptionSingleCharacterAllowed() {
        assertDoesNotThrow(() -> new Appointment("1", futureDate(), "A"));
    }

    @Test
    void testGettersReturnExactConstructorValues() {
        Date date = futureDate();
        Appointment appointment = new Appointment("ABC123", date, "Follow-up visit");

        assertEquals("ABC123", appointment.getAppointmentId());
        assertEquals(date, appointment.getAppointmentDate());
        assertEquals("Follow-up visit", appointment.getDescription());
    }

    @Test
    void testTwoAppointmentsWithDifferentDataAreIndependent() {
        Appointment first = new Appointment("1", futureDate(), "First");
        Appointment second = new Appointment("2", futureDate(), "Second");

        assertNotEquals(first.getAppointmentId(), second.getAppointmentId());
        assertNotEquals(first.getDescription(), second.getDescription());
    }

    @Test
    void testAppointmentIdExactlyElevenCharsBoundary() {
        String elevenChars = "a".repeat(11);
        assertThrows(IllegalArgumentException.class,
                () -> new Appointment(elevenChars, futureDate(), "Checkup"));
    }

    @Test
    void testDescriptionOneOverMaxLengthBoundary() {
        String fiftyOneChars = "a".repeat(51);
        assertThrows(IllegalArgumentException.class,
                () -> new Appointment("1", futureDate(), fiftyOneChars));
    }

    @Test
    void testTwoAppointmentsWithSameDateAreIndependentObjects() {
        Date sharedDate = futureDate();
        Appointment first = new Appointment("1", sharedDate, "First");
        Appointment second = new Appointment("2", sharedDate, "Second");

        assertEquals(first.getAppointmentDate(), second.getAppointmentDate());
        assertNotEquals(first.getAppointmentId(), second.getAppointmentId());
    }

    @Test
    void testLaterFutureDateIsAcceptedAndDistinctFromEarlierFutureDate() {
        Appointment first = new Appointment("1", futureDate(), "First");
        Appointment second = new Appointment("2", laterFutureDate(), "Second");

        assertNotEquals(first.getAppointmentDate(), second.getAppointmentDate());
    }

    @Test
    void testEmptyAppointmentIdIsAssumedValid() {
        Appointment appointment = new Appointment("", futureDate(), "Checkup");
        assertEquals("", appointment.getAppointmentId());
    }

    @Test
    void testEmptyDescriptionIsAssumedValid() {
        Appointment appointment = new Appointment("1", futureDate(), "");
        assertEquals("", appointment.getDescription());
    }

    // ---------- Added: combined boundary + all-fields-maxed construction ----------

    @Test
    void testIdAndDescriptionBothAtMaxLengthSimultaneously() {
        String maxId = "a".repeat(10);
        String maxDescription = "b".repeat(50);
        Appointment appointment = new Appointment(maxId, futureDate(), maxDescription);

        assertEquals(maxId, appointment.getAppointmentId());
        assertEquals(maxDescription, appointment.getDescription());
    }

    @Test
    void testDescriptionWithWhitespaceOnlyIsAssumedValid() {
        // No trim/blank check has been confirmed in the source, so whitespace-only
        // is expected to behave the same as any other non-null, non-too-long string.
        // Flip to assertThrows if the real constructor rejects blank descriptions.
        assertDoesNotThrow(() -> new Appointment("1", futureDate(), "   "));
    }

    @Test
    void testDescriptionWithSpecialCharactersAllowed() {
        String description = "Follow-up: 30 min, room #4 (urgent)!";
        Appointment appointment = new Appointment("1", futureDate(), description);
        assertEquals(description, appointment.getDescription());
    }

    @Test
    void testAppointmentIdWithNonAlphanumericCharactersAllowed() {
        // No character-class restriction has been confirmed for the id field,
        // only a length check -- this pins that assumption down explicitly.
        Appointment appointment = new Appointment("A-1_2", futureDate(), "Checkup");
        assertEquals("A-1_2", appointment.getAppointmentId());
    }
}