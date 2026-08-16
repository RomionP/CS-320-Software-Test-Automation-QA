//Romi'on Price
// July 19, 2026
// SNHU CS-320 3-2 Milestone: Contact Service
package test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import contact.Contact;

import static org.junit.jupiter.api.Assertions.*;

public class ContactTest {
	/*
	 * Contact rejects invalid input by throwing IllegalArgumentException
	 * instead of truncating or substituting placeholder values. So each
	 * "invalid" test below constructs a Contact with exactly one bad field and
	 * asserts that construction throws. Each "valid boundary" test constructs a
	 * Contact at the maximum allowed length and asserts it does NOT throw.
	 *
	 * ContactID is not tested for null/length because it is generated
	 * internally — there is no way for a caller to pass in a bad contactID.
	 * It is also not tested for being non-updatable, since there is no setter
	 * at all for that field.
	 */

	// ----- First Name -----

	@Test
	@DisplayName("First name over 10 characters throws IllegalArgumentException")
	void testFirstNameTooLongThrows() {
		assertThrows(IllegalArgumentException.class,
				() -> new Contact("OllyOllyOxenFree", "LastName", "5555551111", "Address"));
	}

	@Test
	@DisplayName("First name of exactly 10 characters is accepted")
	void testFirstNameAtMaxLengthIsValid() {
		Contact contact = new Contact("1234567890", "LastName", "5555551111", "Address");
		assertEquals("1234567890", contact.getFirstName());
	}

	@Test
	@DisplayName("Null first name throws IllegalArgumentException")
	void testFirstNameNullThrows() {
		assertThrows(IllegalArgumentException.class,
				() -> new Contact(null, "LastName", "5555551111", "Address"));
	}

	// ----- Last Name -----

	@Test
	@DisplayName("Last name over 10 characters throws IllegalArgumentException")
	void testLastNameTooLongThrows() {
		assertThrows(IllegalArgumentException.class,
				() -> new Contact("FirstName", "OllyOllyOxenFree", "5555551111", "Address"));
	}

	@Test
	@DisplayName("Last name of exactly 10 characters is accepted")
	void testLastNameAtMaxLengthIsValid() {
		Contact contact = new Contact("FirstName", "1234567890", "5555551111", "Address");
		assertEquals("1234567890", contact.getLastName());
	}

	@Test
	@DisplayName("Null last name throws IllegalArgumentException")
	void testLastNameNullThrows() {
		assertThrows(IllegalArgumentException.class,
				() -> new Contact("FirstName", null, "5555551111", "Address"));
	}

	// ----- Phone Number -----

	@Test
	@DisplayName("Phone number with more than 10 digits throws IllegalArgumentException")
	void testPhoneTooLongThrows() {
		assertThrows(IllegalArgumentException.class,
				() -> new Contact("FirstName", "LastName", "55555555555", "Address"));
	}

	@Test
	@DisplayName("Phone number with fewer than 10 digits throws IllegalArgumentException")
	void testPhoneTooShortThrows() {
		assertThrows(IllegalArgumentException.class,
				() -> new Contact("FirstName", "LastName", "555555", "Address"));
	}

	@Test
	@DisplayName("Phone number with non-digit characters throws IllegalArgumentException")
	void testPhoneNonDigitsThrows() {
		assertThrows(IllegalArgumentException.class,
				() -> new Contact("FirstName", "LastName", "555-555-1111", "Address"));
	}

	@Test
	@DisplayName("Phone number of exactly 10 digits is accepted")
	void testPhoneAtExactLengthIsValid() {
		Contact contact = new Contact("FirstName", "LastName", "5555551111", "Address");
		assertEquals("5555551111", contact.getNumber());
	}

	@Test
	@DisplayName("Null phone number throws IllegalArgumentException")
	void testPhoneNullThrows() {
		assertThrows(IllegalArgumentException.class,
				() -> new Contact("FirstName", "LastName", null, "Address"));
	}

	// ----- Address -----

	@Test
	@DisplayName("Address over 30 characters throws IllegalArgumentException")
	void testAddressTooLongThrows() {
		assertThrows(IllegalArgumentException.class,
				() -> new Contact("FirstName", "LastName", "5555551111",
						"123456789 is nine characters long" + "123456789 is another nine characters long"));
	}

	@Test
	@DisplayName("Address of exactly 30 characters is accepted")
	void testAddressAtMaxLengthIsValid() {
		String thirtyChars = "123456789012345678901234567890";
		thirtyChars = thirtyChars.substring(0, 30);
		Contact contact = new Contact("FirstName", "LastName", "5555551111", thirtyChars);
		assertEquals(thirtyChars, contact.getAddress());
	}

	@Test
	@DisplayName("Null address throws IllegalArgumentException")
	void testAddressNullThrows() {
		assertThrows(IllegalArgumentException.class,
				() -> new Contact("FirstName", "LastName", "5555551111", null));
	}

	// ----- Contact ID -----

	@Test
	@DisplayName("Contact ID is generated, non-null, and 10 characters or fewer")
	void testContactIDIsValid() {
		Contact contact = new Contact("FirstName", "LastName", "5555551111", "Address");
		assertNotNull(contact.getContactID(), "Contact ID was null.");
		assertTrue(contact.getContactID().length() <= 10, "Contact ID has more than 10 characters.");
	}
}