package appointment;
import java.util.Date;
/*
 * 
 * 
 * Field Constraints
 * appointmentId     required, non-null, max length 10, Not updatable after creation
 * date       required, non-null, cannot be in the past
 * 
 * 
 */
public class Appointment {

	private final String appointmentId;
	private final Date appointmentDate;
	private String description;
	
	
	public Appointment(String appointmentId, Date appointmentDate, String description) {
		
		if (appointmentId == null || appointmentId.length() > 10) {
			throw new IllegalArgumentException("Appointment ID cannot be null and must not exceed 10 characters");
		}
		if (appointmentDate == null) {
			throw new IllegalArgumentException("Appointment date cannot be null");
		}
		if (appointmentDate.before(new Date())) {
			throw new IllegalArgumentException("Appointment date cannot be in the past");
		}
		if (description == null || description.length() > 50) {
			throw new IllegalArgumentException("Appointment Description cannot be null and must not exceed 50 characters");
		}
		
	this.appointmentId = appointmentId;
	this.description = description;
	this.appointmentDate = appointmentDate;
	}
	
	public String getAppointmentId() {
		return appointmentId;
	}
	public String getDescription() {
		return description;
	}
	public Date getAppointmentDate() {
		return appointmentDate;
	}
}
