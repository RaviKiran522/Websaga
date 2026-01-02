package com.example.websaga.modals;

import jakarta.persistence.Entity;

@Entity
public class Branch extends BaseEntity {
    private String name;
    private String code;
}
