package com.example.spring;

public class Contact {
    private String fullName;
    private String position;
    private String dateOfBirth;
    private String phoneNumber;
    private String email;

    public Contact(String fullName, String position, String dateOfBirth,
                   String phoneNumber, String email) {
        this.fullName = fullName;
        this.position = position;
        this.dateOfBirth = dateOfBirth;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    @Override
    public String toString() {
        return String.format("Имя: %s | Должность: %s | День рождения: %s | Тел.: %s | E-mail: %s",
                fullName, position, dateOfBirth, phoneNumber, email);
    }

    public String getFullName() {
        return fullName;
    }

    public String getPosition() {
        return position;
    }

    public String getBirthDate() {
        return dateOfBirth;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }
}