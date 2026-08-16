package appointment;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


public class AppointmentService {


	private final Map<String, Appointment> appointments = new ConcurrentHashMap<>();

	/* creates and stores new appointment
	 *
	 * Throws IllegalArgumentException if the ID already exists or any field is invalid
	 */

	public void AddAppointment(String appointmentId,String description, Date appointmentDate )
	{
		if (appointments.containsKey(appointmentId)) {
			throw new IllegalArgumentException("An appointment with this ID already exists: " + appointmentId);
		}
		Appointment appointment = new Appointment(appointmentId, appointmentDate, description);
		appointments.put(appointmentId, appointment);
	}

	/*
	 * Updates the date and description of an existing appointment.
	 * The appointmentId itself is never changed once an appointment is created.
	 *
	 * Throws IllegalArgumentException if no appointment exists with this ID,
	 * or if the new date/description are invalid.
	 */

	public void updateAppointment(String appointmentId, String description, Date appointmentDate) {
		if (!appointments.containsKey(appointmentId)) {
			throw new IllegalArgumentException("No appointment found with this ID: " + appointmentId);
		}
		Appointment updated = new Appointment(appointmentId, appointmentDate, description);
		appointments.put(appointmentId, updated);
	}

	/*
	 * Removes the appointment with this given ID
	 * Throws exception if no such appointment exists
	 */

	public void deleteAppointment(String appointmentId) {
		if(!appointments.containsKey(appointmentId)) {
			throw new IllegalArgumentException("No appointment found with this ID: " + appointmentId);
		}
		appointments.remove(appointmentId);
	}
	//helper for verifying state in tests

	public Appointment getAppointment(String appointmentId) {
		return appointments.get(appointmentId);
	}

}