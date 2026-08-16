
//Romi'on Price
// July 19, 2026
// SNHU CS-320 3-2 Milestone: Contact Service
package test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import contact.Contact;
import contact.ContactService;

@TestMethodOrder(OrderAnnotation.class)
public class ContactServiceTest {

    /*
     * Each test creates its own fresh ContactService, adds a contact, and then
     * reads back the contactID that was actually assigned instead of guessing
     * it. This makes each test self-contained: it no longer matters what order
     * tests run in, whether the contactID counter is static/shared across
     * instances, or how many contacts other tests created before this one.
     */

    // Helper: grabs the ID of the most recently added contact in this service
    private String lastAddedId(ContactService service) {
        return service.contactList.get(service.contactList.size() - 1).getContactID();
    }

    @Test
    @DisplayName("Test to Update First Name.")
    @Order(1)
    void testUpdateFirstName() {
        ContactService service = new ContactService();
        service.addContact("Dr.", "Cross", "5555551111", "123 Lollypop Lane");
        String id = lastAddedId(service);

        service.updateFirstName("Joe", id);

        service.displayContactList();
        assertEquals("Joe", service.getContact(id).getFirstName(), "First name was not updated.");
    }

    @Test
    @DisplayName("Test to Update Last Name.")
    @Order(2)
    void testUpdateLastName() {
        ContactService service = new ContactService();
        service.addContact("Dr.", "Cross", "5555551111", "123 Lollypop Lane");
        String id = lastAddedId(service);

        service.updateLastName("Mama", id);

        service.displayContactList();
        assertEquals("Mama", service.getContact(id).getLastName(), "Last name was not updated.");
    }

    @Test
    @DisplayName("Test to update phone number.")
    @Order(3)
    void testUpdatePhoneNumber() {
        ContactService service = new ContactService();
        service.addContact("Dr.", "Cross", "5555551111", "123 Lollypop Lane");
        String id = lastAddedId(service);

        service.updateNumber("5555550000", id);

        assertEquals("5555550000", service.getContact(id).getNumber(), "Phone number was not updated.");
    }

    @Test
    @DisplayName("Test to update address.")
    @Order(4)
    void testUpdateAddress() {
        ContactService service = new ContactService();
        service.addContact("Dr.", "Cross", "5555551111", "123 Lollypop Lane");
        String id = lastAddedId(service);

        service.updateAddress("555 Nowhere Ave", id);

        service.displayContactList();
        assertEquals("555 Nowhere Ave", service.getContact(id).getAddress(), "Address was not updated.");
    }

    @Test
    @DisplayName("Test to ensure that service correctly deletes contacts.")
    @Order(5)
    void testDeleteContact() {
        ContactService service = new ContactService();
        service.addContact("Dr.", "Cross", "5555551111", "123 Lollypop Lane");
        String id = lastAddedId(service);

        service.deleteContact(id);

        // Ensure that the contactList is now empty by comparing to a fresh empty list
        ArrayList<Contact> contactListEmpty = new ArrayList<Contact>();

        service.displayContactList();
        assertEquals(service.contactList, contactListEmpty, "The contact was not deleted.");
    }

    @Test
    @DisplayName("Test to ensure that service can add a contact.")
    @Order(6)
    void testAddContact() {
        ContactService service = new ContactService();
        service.addContact("Dr.", "Cross", "5555551111", "123 Lollypop Lane");
        String id = lastAddedId(service);

        service.displayContactList();
        assertNotNull(service.getContact(id), "Contact was not added correctly.");
    }
}

