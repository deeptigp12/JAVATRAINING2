package com;

import lombok.*;
import javax.persistence.*;

@Entity
@Table(name = "Employee1")  // ✅ new table name
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee1 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String empName;
    private double salary;
    
 // ✅ Bidirectional
    @ManyToOne
    @JoinColumn(name = "department_id") // FK column
    private Department department;
}
