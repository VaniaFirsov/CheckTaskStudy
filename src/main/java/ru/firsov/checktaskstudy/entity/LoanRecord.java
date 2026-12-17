package ru.firsov.checktaskstudy.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name="loan record")
public class LoanRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Column
    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name="employee_id")
    Employee employee;
    @Column
    //сделать связь one-to-one с equipment
    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "equipment_id")
    Equipment equipment;
    @Column
    LocalDateTime issuedAt;
    @Column(nullable = true)
    LocalDateTime returnedAt;
    @Column
    LoanStatus status;
}
