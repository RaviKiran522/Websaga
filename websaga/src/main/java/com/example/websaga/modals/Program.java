package com.example.websaga.modals;

import jakarta.persistence.Entity;

@Entity
public class Program extends BaseEntity {

    private String name;

    // getters & setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
