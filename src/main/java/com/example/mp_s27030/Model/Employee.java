package com.example.mp_s27030.Model;

import com.example.mp_s27030.util.ObjectPlus;

import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Employee class represents an employee in the system.
 * It extends ObjectPlus to allow for dynamic extension of objects.
 * It implements Runnable to allow for concurrent execution of work hours tracking.
 */
public abstract class Employee extends ObjectPlus implements Runnable {
    private Person person;
    private Float salaryPerHour;
    private Integer empID;
    private LocalDateTime employmentDate;
    public static Float employeeDiscount = 0.1f;
    private LocalTime workHours;

    /**
     * Constructor for Employee class.
     * Initializes the employee with salary per hour, employee ID, and employment date.
     *
     * @param salaryPerHour  the salary per hour of the employee
     * @param empID          the employee ID
     * @param employmentDate the employment date
     */
    public Employee(Float salaryPerHour, Integer empID, LocalDateTime employmentDate) {
        try {
            setSalaryPerHour(salaryPerHour);
            setEmpID(empID);
            setEmploymentDate(employmentDate);
            this.workHours = LocalTime.of(0, 0, 0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            removeObjectFromExtension();
            throw e;
        }
    }

    /**
     * Returns the salary per hour of the employee.
     *
     * @return the salary per hour
     */
    public Float getSalaryPerHour() {
        return salaryPerHour;
    }

    /**
     * Sets the salary per hour of the employee.
     * Throws an exception if the salary is negative or null.
     *
     * @param salaryPerHour the salary per hour to set
     */
    public void setSalaryPerHour(Float salaryPerHour) {
        if (salaryPerHour == null || salaryPerHour < 0) {
            throw new IllegalArgumentException("Salary cannot be negative");
        }
        this.salaryPerHour = salaryPerHour;
    }

    /**
     * Returns the employee ID of the employee.
     *
     * @return the employee ID
     */
    public Integer getEmpID() {
        return empID;
    }

    /**
     * Sets the employee ID of the employee.
     * Throws an exception if the employee ID is negative or null.
     *
     * @param empID the employee ID to set
     */
    public void setEmpID(Integer empID) {
        if (empID == null || empID < 0) {
            throw new IllegalArgumentException("Employee ID cannot be negative");
        }
        this.empID = empID;
    }

    /**
     * Returns years of experience based on the employment date.
     *
     * @return the years of experience as a LocalDateTime object
     */
    public LocalDateTime getExperience() {
        return LocalDateTime.now().minusYears(employmentDate.getYear());
    }

    /**
     * Sets the employment date of the employee.
     * Throws an exception if the employment date is in the future or null.
     *
     * @param employmentDate the employment date to set
     */
    public void setEmploymentDate(LocalDateTime employmentDate) {
        if (employmentDate == null || employmentDate.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Employment date cannot be in the future");
        }
        this.employmentDate = employmentDate;
    }

    /**
     * Computes work hours based on the current time.
     */
    @Override
    public void run() {
        try {
            while (true) {
                Thread.sleep(60000);
                this.workHours = this.workHours.plusMinutes(1);
                System.out.println(this.workHours);
            }
        } catch (InterruptedException e) {
            System.out.println("Employee work interrupted");
        }
    }

    /**
     * Returns the employment date of the employee.
     *
     * @return the employment date as a LocalDateTime object
     */
    public LocalDateTime getEmploymentDate() {
        return employmentDate;
    }

    /**
     * Abstract method to remove associations related to the employee.
     * This method must be implemented by subclasses.
     */
    public abstract void removeAssociations();

    /**
     * Sets the associated person for the employee.
     * Throws an exception if the person is null.
     *
     * @param person the Person object to associate with the employee
     * @throws IllegalArgumentException if the person is null
     */
    public void setPerson(Person person) {
        if (person == null) {
            throw new IllegalArgumentException("Person cannot be null");
        }
        this.person = person;
        person.setEmployee(this);
    }
}
