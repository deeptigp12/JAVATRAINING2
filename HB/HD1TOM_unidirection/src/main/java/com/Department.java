package com;

import lombok.*;
import javax.persistence.*;
import java.util.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String deptName;
//
//    // Unidirectional OneToMany
//    @OneToMany(cascade = CascadeType.ALL)
//    @JoinColumn(name = "department_id") // FK in Employee1 table
//    private List<Employee1> employees = new ArrayList<>();
    
    

    // ✅ Bidirectional OneToMany Example
    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
    private List<Employee1> employees = new ArrayList<>();
}
