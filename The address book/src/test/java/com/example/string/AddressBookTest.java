package com.example.string;

import com.example.spring.AddressBook;
import com.example.spring.Contact;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AddressBookTest {

    private AddressBook addressBook;

    @BeforeEach
    void setup() {
        addressBook = new AddressBook();
    }

    @Test
    void shouldAddContactSuccessfully() {
        Contact contact = new Contact("Сергей Михайлов", "Директор", "1975-03-25", "+79219876543", "sergey@company.ru");
        addressBook.addContact(contact);
        assertNotNull(addressBook.findById("Сергей Михайлов"));
    }

    @Test
    void shouldRemoveExistingContact() {
        Contact contact = new Contact("Елена Иванова", "HR-менеджер", "1988-08-15", "+79215556677", "elena@hr.ru");
        addressBook.addContact(contact);
        addressBook.removeContact("Елена Иванова");
        assertNull(addressBook.findById("Елена Иванова"));
    }

    @Test
    void shouldFailToFindNonexistentContact() {
        assertNull(addressBook.findById("Антон Смирнов"));
    }

    @Test
    void shouldHandleDuplicateContacts() {
        Contact firstContact = new Contact("Алексей Сидоров", "Специалист поддержки", "1990-01-01", "+79211112233", "alexey.sidirov@gmail.com");
        addressBook.addContact(firstContact);
        boolean result = addressBook.addContact(firstContact);
        assertFalse(result, "Дублирование контакта недопустимо");
    }

    @Test
    void shouldShowNoContactsWhenEmpty() {
        assertTrue(addressBook.getAllContacts().isEmpty(), "Книга должна быть пустой изначально");
    }
}