package com.linkcode.Library;

public class Students extends Account {

    private String name;
    private String email;

    public Students(String name, String email) {
        super("Student", "Student@123");
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}