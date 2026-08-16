//Romi'on Price
// July 19, 2026
// SNHU CS-320 3-2 Milestone: Contact Service

package contact;

import java.util.concurrent.atomic.AtomicLong;

public class Contact {
    private final String contactID; // unique identifier, immutable
    private String firstName;
    private String lastName;
    private String phone;
    private String address;
    private static AtomicLong idGenerator = new AtomicLong();

    // CONSTRUCTOR
    /*
     * The constructor takes first name, last name, phone number, and address as
     * parameters. It generates a new unique contactID (max 10 characters,
     * never null, never updatable  after creation).
     *
     * Every field is validated against the customer's requirements. If any
     * field violates its requirement (null, too long, wrong format), the
     * constructor throws an IllegalArgumentException rather than silently
     * substituting a placeholder value — invalid input should be rejected,
*/
    public  Contact(String firstName, String lastName, String phone, String address) {

    	this.contactID = String.valueOf(idGenerator.getAndIncrement());
		setFirstName(firstName);
        setLastName(lastName);
        setNumber(phone);
        setAddress(address);
    }

    // GETTERS
    public String getContactID() {
        return contactID;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getNumber() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    // SETTERS
    /*
     * The setters enforce the same validation rules as the constructor.
     * Invalid input throws IllegalArgumentException instead of being
     * silently replaced with a placeholder.
     */
    public void setFirstName(String firstName) {
        if (firstName == null) {
            throw new IllegalArgumentException("First name cannot be null.");
        }
        if (firstName.isEmpty() || firstName.length() > 10) {
            throw new IllegalArgumentException("First name must be 1-10 characters.");
        }
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        if (lastName == null) {
            throw new IllegalArgumentException("Last name cannot be null.");
        }
        if (lastName.isEmpty() || lastName.length() > 10) {
            throw new IllegalArgumentException("Last name must be 1-10 characters.");
        }
        this.lastName = lastName;
    }

    public void setNumber(String number) {
        if (number == null) {
            throw new IllegalArgumentException("Phone number cannot be null.");
        }
        if (!number.matches("\\d{10}")) {
            throw new IllegalArgumentException("Phone number must be exactly 10 digits.");
        }
        this.phone = number;
    }

    public void setAddress(String address) {
        if (address == null) {
            throw new IllegalArgumentException("Address cannot be null.");
        }
        if (address.isEmpty() || address.length() > 30) {
            throw new IllegalArgumentException("Address must be 1-30 characters.");
        }
        this.address = address;
    }
}