package com.example.websaga.modals;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User extends BaseEntity {

    private String role; // ADMIN, FACULTY
    private String honorific;
    private String name;
    private String empId;
    private String phone;

    @Column(unique = true)
    private String email;

    private String password;

    // getters & setters
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getHonorific() { return honorific; }
    public void setHonorific(String honorific) { this.honorific = honorific; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmpId() { return empId; }
    public void setEmpId(String empId) { this.empId = empId; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
