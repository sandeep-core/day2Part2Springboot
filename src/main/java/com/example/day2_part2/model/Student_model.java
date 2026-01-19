package com.example.day2_part2.model;

public class Student_model {
    private int id;
    private String name;
    private String email;

    public Student_model(){

    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Student_model(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }
}
