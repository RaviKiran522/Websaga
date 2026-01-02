package com.example.websaga.modals;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

@Entity
public class ProgramBranch extends BaseEntity {

    @ManyToOne
    private Program program;

    @ManyToOne
    private Branch branch;
}
