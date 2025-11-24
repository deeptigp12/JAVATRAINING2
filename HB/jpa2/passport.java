package jpa2;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import jpa2.passenger;  // Import from parent package
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.ToString;
import lombok.EqualsAndHashCode;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "passenger")  // Exclude to prevent recursion
@EqualsAndHashCode(exclude = "passenger")  // Exclude to prevent recursion
public class passport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String passportNumber;
    
    @OneToOne(optional = false)
    @JoinColumn(name = "passenger_id", unique = true)
    private passenger passenger;
}
