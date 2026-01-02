package com.example.websaga.modals;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

@Entity
public class Course extends BaseEntity {

    private String code;
    private String name;
    private String courseType;
    private String electiveType;
    private int credits;
    private int year;
    private int semester;

    @ManyToOne
    private Branch branch;

    @ManyToOne
    private Regulation regulation;
}
