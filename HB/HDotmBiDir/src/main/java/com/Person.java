package com;

import javax.persistence.*;
import lombok.*;

@Entity
@Table(name = "Person")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private int age;

    @OneToOne(mappedBy = "person", cascade = CascadeType.ALL)
    private Passport passport;

}
