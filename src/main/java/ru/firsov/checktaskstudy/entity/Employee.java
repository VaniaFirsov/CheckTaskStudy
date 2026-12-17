package ru.firsov.checktaskstudy.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "employee")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Column(nullable = false)
    String fullName;
    @Column(nullable = false, unique = true)
    String email;
    @Column(nullable = false)
    String department;
}
