package com.example.string;

import com.example.spring.Contact;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ContactTest {

    private Contact contact;

    @BeforeEach
    void setup() {
        contact = new Contact("Игорь Сергеев", "Старший инженер", "1985-05-10", "+79211234567", "igor.sergeev@example.com");
    }

    @Test
    void shouldReturnCorrectFullName() {
        assertEquals("Игорь Сергеев", contact.getFullName(), "ФИО должно совпадать");
    }

    @Test
    void shouldReturnCorrectPosition() {
        assertEquals("Старший инженер", contact.getPosition(), "Должность должна совпадать");
    }

    @Test
    void shouldReturnCorrectBirthDate() {
        assertEquals("1985-05-10", contact.getBirthDate(), "Дата рождения должна совпадать");
    }

    @Test
    void shouldReturnCorrectPhoneNumber() {
        assertEquals("+79211234567", contact.getPhoneNumber(), "Телефон должен совпадать");
    }

    @Test
    void shouldReturnCorrectEmail() {
        assertEquals("igor.sergeev@example.com", contact.getEmail(), "E-mail должен совпадать");
    }
}