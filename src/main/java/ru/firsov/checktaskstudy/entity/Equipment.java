package ru.firsov.checktaskstudy.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="equipment")
public class Equipment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Column(nullable = false)
    Type type;
    @Column(nullable = false)
    String model;
    @Column(unique = true, nullable = false)
    String serialNumber;
    @Column(nullable = false)
    EquipmentStatus status;
}
