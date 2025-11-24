package com;

import javax.persistence.*;
import lombok.*;

@Entity
@Table(name = "Passport")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Passport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String passportNumber;
    private String nationality;
    
    @OneToOne
    @JoinColumn(name = "person_id")   // FK now in Passport table
    private Person person;
    
}
