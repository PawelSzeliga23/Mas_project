package com.example.mp_s27030.Model;

import com.example.mp_s27030.util.ObjectPlus;

import java.time.LocalDateTime;

/**
 * Person class represents a person in the system.
 * It can be either an employee or a client.
 * It contains personal information and methods to manage its state.
 */
public class Person extends ObjectPlus {
    private String name;
    private String surname;
    private String email;
    private String phoneNumber;
    private Employee employee;
    private Client client;

    /**
     * Constructor for Person class.
     * Initializes the person with name, surname, email, and phone number.
     *
     * @param name        the name of the person
     * @param surname     the surname of the person
     * @param email       the email of the person
     * @param phoneNumber the phone number of the person
     */
    public Person(String name, String surname, String email, String phoneNumber) {
        super();
        try {
            setName(name);
            setSurname(surname);
            setEmail(email);
            setPhoneNumber(phoneNumber);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            removeObjectFromExtension();
            throw e;
        }
    }

    /**
     * Creates a client for this person.
     * If the person is already a client, it throws an exception.
     *
     * @param address        the address of the client
     * @param discountPoints the discount points of the client
     */
    public void makeClient(Address address, Integer discountPoints) {
        if (client != null) {
            throw new IllegalStateException("This person is already a client");
        }
        this.client = new Client(address, discountPoints);
        this.client.setPerson(this);
    }

    /**
     * Creates a sound technician for this person.
     * If the person is already an employee, it throws an exception.
     *
     * @param salaryPerHour  the salary per hour of the sound technician
     * @param empID          the employee ID of the sound technician
     * @param employmentDate the employment date of the sound technician
     * @param education      the education of the sound technician
     */
    public void makeSoundTechnician(Float salaryPerHour, Integer empID, LocalDateTime employmentDate, String education) {
        if (employee != null) {
            throw new IllegalStateException("This person is already an employee");
        }
        this.employee = new SoundTechnician(salaryPerHour, empID, employmentDate, education);
        this.employee.setPerson(this);
    }

    /**
     * Creates a manager for this person.
     * If the person is already an employee, it throws an exception.
     *
     * @param salaryPerHour  the salary per hour of the manager
     * @param empID          the employee ID of the manager
     * @param employmentDate the employment date of the manager
     */
    public void makeManager(Float salaryPerHour, Integer empID, LocalDateTime employmentDate) {
        if (employee != null) {
            throw new IllegalStateException("This person is already an employee");
        }
        this.employee = new Manager(salaryPerHour, empID, employmentDate);
    }

    /**
     * Changes the position of the employee to Manager.
     * If the person is not an employee or is already a manager, it throws an exception.
     */
    public void changePositionToManager() {
        if (employee == null) {
            throw new IllegalStateException("This person is not an employee");
        }
        if (employee instanceof SoundTechnician) {
            Employee tempEmployee = this.employee;
            employee = new Manager(tempEmployee.getSalaryPerHour(), tempEmployee.getEmpID(), tempEmployee.getEmploymentDate());
            tempEmployee.removeObjectFromExtension();
        } else if (employee instanceof Manager) {
            throw new IllegalStateException("This person is already a manager");
        } else {
            throw new IllegalStateException("Unknown employee type");
        }
    }

    /**
     * Changes the position of the employee to SoundTechnician.
     * If the person is not an employee or is already a sound technician, it throws an exception.
     *
     * @param education the education of the sound technician
     */
    public void changePositionToSoundTechnician(String education) {
        if (employee == null) {
            throw new IllegalStateException("This person is not an employee");
        }
        if (employee instanceof Manager) {
            Employee tempEmployee = this.employee;
            employee = new SoundTechnician(tempEmployee.getSalaryPerHour(), tempEmployee.getEmpID(), tempEmployee.getEmploymentDate(), education);
            tempEmployee.removeObjectFromExtension();
        } else if (employee instanceof SoundTechnician) {
            throw new IllegalStateException("This person is already a sound technician");
        } else {
            throw new IllegalStateException("Unknown employee type");
        }
    }

    /**
     * Gets the name of the person.
     *
     * @return the name of the person
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the person.
     * Throws an exception if the name is null or empty.
     *
     * @param name the name to set
     */
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.name = name;
    }

    /**
     * Gets the surname of the person.
     *
     * @return the surname of the person
     */
    public String getSurname() {
        return surname;
    }

    /**
     * Sets the surname of the person.
     * Throws an exception if the surname is null or empty.
     *
     * @param surname the surname to set
     */
    public void setSurname(String surname) {
        if (surname == null || surname.isBlank()) {
            throw new IllegalArgumentException("Surname cannot be null or empty");
        }
        this.surname = surname;
    }

    /**
     * Gets the email of the person.
     *
     * @return the email of the person
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email of the person.
     * Throws an exception if the email is null, empty, not valid, longer than 50 characters, or already exists.
     *
     * @param email the email to set
     */
    public void setEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        } else if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Email is not valid");
        } else if (email.length() > 50) {
            throw new IllegalArgumentException("Email cannot be longer than 50 characters");
        } else if (ObjectPlus.getExtensions(this.getClass()).stream().anyMatch(p -> (!p.equals(this) && p.getEmail().equals(email)))) {
            throw new IllegalArgumentException("Email already exists");
        }
        this.email = email;
    }

    /**
     * Gets the phone number of the person.
     *
     * @return the phone number of the person
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Sets the phone number of the person.
     * Throws an exception if the phone number is null or empty.
     *
     * @param phoneNumber the phone number to set
     */
    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException("Phone number cannot be null or empty");
        }
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                "surname='" + surname + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }

    /**
     * Sets the employee associated with this person.
     *
     * @param employee the employee to set
     */
    public void setEmployee(Employee employee) {
        if (this.employee == null) {
            this.employee = employee;
            this.employee.setPerson(this);
        }
    }

    /**
     * Gets the sound technical associated with this person.
     * If this person is not an employee or is not a sound technician, it returns null.
     *
     * @return the employee if this person is an employee, otherwise null
     */
    public SoundTechnician getSoundTechnician() {
        if (employee != null && employee instanceof SoundTechnician) {
            return (SoundTechnician) employee;
        } else return null;
    }

    /**
     * Gets the client associated with this person.
     * If this person is not client, it throws exception.
     *
     * @return the client if this person is client, otherwise exception
     */
    public Client getClient() {
        if (client != null) {
            return client;
        } else {
            throw new IllegalStateException("This person is not a client");
        }
    }

    /**
     * Sets the client associated with this person.
     * If this person is already a client, it does nothing.
     *
     * @param client the client to set
     */
    public void setClient(Client client) {
        if (this.client == null) {
            this.client = client;
            this.client.setPerson(this);
        }
    }
}
