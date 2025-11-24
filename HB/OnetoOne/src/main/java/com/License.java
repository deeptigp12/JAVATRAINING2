package com;

import javax.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class License {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String licenseNumber;
    private String issueDate;
    private String expiryDate;

    @OneToOne(mappedBy = "license")
    private Driver driver;
}
