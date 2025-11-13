package com.example.spring;

import java.util.ArrayList;
import java.util.List;

public class AddressBook {
    private List<Contact> contacts = new ArrayList<>();

    public boolean addContact(Contact contact) {
        contacts.add(contact);
        System.out.println("Контакт добавлен успешно.");
        return true;
    }

    public void deleteContact(int id) {
        if (id >= 0 && id < contacts.size()) {
            contacts.remove(id);
            System.out.println("Контакт удалён.");
        } else {
            System.out.println("Ошибка: некорректный индекс контакта.");
        }
    }

    public void listContacts() {
        if (contacts.isEmpty()) {
            System.out.println("Нет контактов.");
        } else {
            System.out.println("Список контактов:");
            for (int i = 0; i < contacts.size(); i++) {
                System.out.printf("%d. %s%n", i, contacts.get(i));
            }
        }
    }

    public Contact findById(String fullName) {
        for (Contact contact : contacts) {
            if (contact.getFullName().equals(fullName)) {
                return contact;
            }
        }
        return null;
    }

    public void removeContact(String fullName) {
        contacts.removeIf(contact -> contact.getFullName().equals(fullName));
    }

    public List<Contact> getAllContacts() {
        return new ArrayList<>(contacts);
    }
}