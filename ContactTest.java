//Romi'on Price
// July 19, 2026
// SNHU CS-320 3-2 Milestone: Contact Service
package test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import contact.Contact;

import java.util.HashSet;
import java.util.Set;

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

	@Test
	@DisplayName("Empty first name throws IllegalArgumentException")
	void testFirstNameEmptyThrows() {
		assertThrows(IllegalArgumentException.class,
				() -> new Contact("", "LastName", "5555551111", "Address"));
	}

	@Test
	@DisplayName("First name of exactly 1 character is accepted")
	void testFirstNameAtMinLengthIsValid() {
		Contact contact = new Contact("A", "LastName", "5555551111", "Address");
		assertEquals("A", contact.getFirstName());
	}

	@Test
	@DisplayName("Null first name gives the exact expected message")
	void testFirstNameNullExceptionMessage() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
				() -> new Contact(null, "LastName", "5555551111", "Address"));
		assertEquals("First name cannot be null.", ex.getMessage());
	}

	@Test
	@DisplayName("Invalid-length first name gives the exact expected message")
	void testFirstNameLengthExceptionMessage() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
				() -> new Contact("", "LastName", "5555551111", "Address"));
		assertEquals("First name must be 1-10 characters.", ex.getMessage());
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

	@Test
	@DisplayName("Empty last name throws IllegalArgumentException")
	void testLastNameEmptyThrows() {
		assertThrows(IllegalArgumentException.class,
				() -> new Contact("FirstName", "", "5555551111", "Address"));
	}

	@Test
	@DisplayName("Last name of exactly 1 character is accepted")
	void testLastNameAtMinLengthIsValid() {
		Contact contact = new Contact("FirstName", "B", "5555551111", "Address");
		assertEquals("B", contact.getLastName());
	}

	@Test
	@DisplayName("Null last name gives the exact expected message")
	void testLastNameNullExceptionMessage() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
				() -> new Contact("FirstName", null, "5555551111", "Address"));
		assertEquals("Last name cannot be null.", ex.getMessage());
	}

	@Test
	@DisplayName("Invalid-length last name gives the exact expected message")
	void testLastNameLengthExceptionMessage() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
				() -> new Contact("FirstName", "", "5555551111", "Address"));
		assertEquals("Last name must be 1-10 characters.", ex.getMessage());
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

	@Test
	@DisplayName("Empty phone number throws IllegalArgumentException")
	void testPhoneEmptyThrows() {
		assertThrows(IllegalArgumentException.class,
				() -> new Contact("FirstName", "LastName", "", "Address"));
	}

	@Test
	@DisplayName("Phone number with embedded spaces throws IllegalArgumentException")
	void testPhoneWithSpacesThrows() {
		assertThrows(IllegalArgumentException.class,
				() -> new Contact("FirstName", "LastName", "555 555 1111", "Address"));
	}

	@Test
	@DisplayName("Phone number with a leading zero is accepted")
	void testPhoneWithLeadingZeroIsValid() {
		Contact contact = new Contact("FirstName", "LastName", "0555551111", "Address");
		assertEquals("0555551111", contact.getNumber());
	}

	@Test
	@DisplayName("Null phone number gives the exact expected message")
	void testPhoneNullExceptionMessage() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
				() -> new Contact("FirstName", "LastName", null, "Address"));
		assertEquals("Phone number cannot be null.", ex.getMessage());
	}

	@Test
	@DisplayName("Malformed phone number gives the exact expected message")
	void testPhoneFormatExceptionMessage() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
				() -> new Contact("FirstName", "LastName", "555555", "Address"));
		assertEquals("Phone number must be exactly 10 digits.", ex.getMessage());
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

	@Test
	@DisplayName("Empty address throws IllegalArgumentException")
	void testAddressEmptyThrows() {
		assertThrows(IllegalArgumentException.class,
				() -> new Contact("FirstName", "LastName", "5555551111", ""));
	}

	@Test
	@DisplayName("Address of exactly 1 character is accepted")
	void testAddressAtMinLengthIsValid() {
		Contact contact = new Contact("FirstName", "LastName", "5555551111", "X");
		assertEquals("X", contact.getAddress());
	}

	@Test
	@DisplayName("Null address gives the exact expected message")
	void testAddressNullExceptionMessage() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
				() -> new Contact("FirstName", "LastName", "5555551111", null));
		assertEquals("Address cannot be null.", ex.getMessage());
	}

	@Test
	@DisplayName("Invalid-length address gives the exact expected message")
	void testAddressLengthExceptionMessage() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
				() -> new Contact("FirstName", "LastName", "5555551111", ""));
		assertEquals("Address must be 1-30 characters.", ex.getMessage());
	}

	// ----- Contact ID -----

	@Test
	@DisplayName("Contact ID is generated, non-null, and 10 characters or fewer")
	void testContactIDIsValid() {
		Contact contact = new Contact("FirstName", "LastName", "5555551111", "Address");
		assertNotNull(contact.getContactID(), "Contact ID was null.");
		assertTrue(contact.getContactID().length() <= 10, "Contact ID has more than 10 characters.");
	}

	@Test
	@DisplayName("Two contacts receive different contact IDs")
	void testTwoContactsGetDifferentIds() {
		Contact a = new Contact("FirstName", "LastName", "5555551111", "Address");
		Contact b = new Contact("FirstName", "LastName", "5555551111", "Address");
		assertNotEquals(a.getContactID(), b.getContactID());
	}

	@Test
	@DisplayName("Many contacts all receive unique contact IDs")
	void testManyContactsHaveUniqueIds() {
		Set<String> ids = new HashSet<>();
		for (int i = 0; i < 50; i++) {
			Contact contact = new Contact("FirstName", "LastName", "5555551111", "Address");
			ids.add(contact.getContactID());
		}
		assertEquals(50, ids.size());
	}

	@Test
	@DisplayName("A failed construction still consumes a contact ID from the shared counter")
	void testFailedConstructionStillConsumesAnId() {
		// contactID is generated from a static AtomicLong BEFORE any field
		// validation runs, so even a construction that ultimately throws
		// still permanently burns an ID number.
		Contact a = new Contact("FirstName", "LastName", "5555551111", "Address");
		long idA = Long.parseLong(a.getContactID());

		assertThrows(IllegalArgumentException.class,
				() -> new Contact("FirstName", null, "5555551111", "Address"));

		Contact b = new Contact("FirstName", "LastName", "5555551111", "Address");
		long idB = Long.parseLong(b.getContactID());

		assertEquals(2, idB - idA, "Expected the failed attempt to burn one ID between a and b.");
	}

	// ----- Constructor validation order -----
	// The constructor validates fields in this order: firstName -> lastName
	// -> phone -> address. These pin down which error wins when more than
	// one field is invalid at the same time.

	@Test
	@DisplayName("First name check takes precedence over an invalid last name")
	void testFirstNameCheckTakesPrecedenceOverInvalidLastName() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
				() -> new Contact(null, null, "5555551111", "Address"));
		assertEquals("First name cannot be null.", ex.getMessage());
	}

	@Test
	@DisplayName("Last name check takes precedence over an invalid phone number")
	void testLastNameCheckTakesPrecedenceOverInvalidPhone() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
				() -> new Contact("FirstName", null, "bad-phone", "Address"));
		assertEquals("Last name cannot be null.", ex.getMessage());
	}

	@Test
	@DisplayName("Phone number check takes precedence over an invalid address")
	void testPhoneCheckTakesPrecedenceOverInvalidAddress() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
				() -> new Contact("FirstName", "LastName", null, null));
		assertEquals("Phone number cannot be null.", ex.getMessage());
	}

	// ----- Setters (used independently after construction) -----

	@Test
	@DisplayName("setFirstName updates the first name")
	void testSetFirstNameUpdatesValue() {
		Contact contact = new Contact("FirstName", "LastName", "5555551111", "Address");
		contact.setFirstName("Jane");
		assertEquals("Jane", contact.getFirstName());
	}

	@Test
	@DisplayName("setFirstName with an invalid value throws and leaves the original intact")
	void testSetFirstNameWithInvalidValueLeavesOriginalIntact() {
		Contact contact = new Contact("FirstName", "LastName", "5555551111", "Address");
		assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
		assertEquals("FirstName", contact.getFirstName());
	}

	@Test
	@DisplayName("setLastName updates the last name")
	void testSetLastNameUpdatesValue() {
		Contact contact = new Contact("FirstName", "LastName", "5555551111", "Address");
		contact.setLastName("Smith");
		assertEquals("Smith", contact.getLastName());
	}

	@Test
	@DisplayName("setLastName with an invalid value throws and leaves the original intact")
	void testSetLastNameWithInvalidValueLeavesOriginalIntact() {
		Contact contact = new Contact("FirstName", "LastName", "5555551111", "Address");
		assertThrows(IllegalArgumentException.class, () -> contact.setLastName("OllyOllyOxenFree"));
		assertEquals("LastName", contact.getLastName());
	}

	@Test
	@DisplayName("setNumber updates the phone number")
	void testSetNumberUpdatesValue() {
		Contact contact = new Contact("FirstName", "LastName", "5555551111", "Address");
		contact.setNumber("9998887777");
		assertEquals("9998887777", contact.getNumber());
	}

	@Test
	@DisplayName("setNumber with an invalid value throws and leaves the original intact")
	void testSetNumberWithInvalidValueLeavesOriginalIntact() {
		Contact contact = new Contact("FirstName", "LastName", "5555551111", "Address");
		assertThrows(IllegalArgumentException.class, () -> contact.setNumber("not-a-phone"));
		assertEquals("5555551111", contact.getNumber());
	}

	@Test
	@DisplayName("setAddress updates the address")
	void testSetAddressUpdatesValue() {
		Contact contact = new Contact("FirstName", "LastName", "5555551111", "Address");
		contact.setAddress("456 Oak Ave");
		assertEquals("456 Oak Ave", contact.getAddress());
	}

	@Test
	@DisplayName("setAddress with an invalid value throws and leaves the original intact")
	void testSetAddressWithInvalidValueLeavesOriginalIntact() {
		Contact contact = new Contact("FirstName", "LastName", "5555551111", "Address");
		assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
		assertEquals("Address", contact.getAddress());
	}

	@Test
	@DisplayName("Contact ID remains stable across setter calls")
	void testContactIdRemainsStableAcrossFieldUpdates() {
		Contact contact = new Contact("FirstName", "LastName", "5555551111", "Address");
		String originalId = contact.getContactID();

		contact.setFirstName("Jane");
		contact.setLastName("Smith");
		contact.setNumber("9998887777");
		contact.setAddress("456 Oak Ave");

		assertEquals(originalId, contact.getContactID());
	}
}