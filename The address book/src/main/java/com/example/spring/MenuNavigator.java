package com.example.spring;

import java.util.Scanner;

public class MenuNavigator {
    private Scanner input = new Scanner(System.in);
    private AddressBook addressBook = new AddressBook();

    public void showMenu() {
        while (true) {
            System.out.println("\nМеню:\n"
                    + "1. Добавить контакт\n"
                    + "2. Удалить контакт\n"
                    + "3. Список контактов\n"
                    + "4. Выход");
            System.out.print("Выбор: ");
            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    addContact();
                    break;
                case 2:
                    deleteContact();
                    break;
                case 3:
                    listContacts();
                    break;
                case 4:
                    System.out.println("До встречи!");
                    System.exit(0);
                default:
                    System.out.println("Ошибка выбора. Повторите.");
            }
        }
    }

    private void addContact() {
        System.out.print("ФИО: ");
        String fio = input.nextLine();
        System.out.print("Должность: ");
        String position = input.nextLine();
        System.out.print("Дата рождения: ");
        String dob = input.nextLine();
        System.out.print("Телефон: ");
        String phone = input.nextLine();
        System.out.print("E-mail: ");
        String email = input.nextLine();

        Contact contact = new Contact(fio, position, dob, phone, email);
        addressBook.addContact(contact);
    }

    private void deleteContact() {
        addressBook.listContacts();
        System.out.print("Введите ID контакта для удаления: ");
        int id = input.nextInt();
        input.nextLine();
        addressBook.deleteContact(id);
    }

    private void listContacts() {
        addressBook.listContacts();
    }
}