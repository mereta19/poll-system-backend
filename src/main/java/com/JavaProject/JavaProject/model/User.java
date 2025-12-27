package com.JavaProject.JavaProject.model;

import java.time.LocalDate;

public class User {
    Long id;
    String firstName;
    String lastName;
    String email;
    Integer age;
    String address;
    LocalDate dateOfJoined;

    public User() {
    }

    public User(Long id, String firstName, String lastName, String email, Integer age, String address, LocalDate dateOfJoined) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.age = age;
        this.address = address;
        this.dateOfJoined = dateOfJoined;
    }

    public Long getId() {
        return this.id;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getEmail() {
        return this.email;
    }

    public Integer getAge() {
        return this.age;
    }

    public String getAddress() {
        return this.address;
    }

    public LocalDate getDateOfJoined() {
        return this.dateOfJoined;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setDateOfJoined(LocalDate dateOfJoined) {
        this.dateOfJoined = dateOfJoined;
    }

}

