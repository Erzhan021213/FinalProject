package entity;

import enums.FamilyStatus;
import enums.Gender;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "customers")
@Entity
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "customer_gen")
    @SequenceGenerator(name = "customer_gen", sequenceName = "customer_seq", allocationSize = 1)
    private Long id;
    private String fistName;
    private String lastName;
    private String email;
    private LocalDate dateOfBirth;
    private Gender gender;
    private String nationality;
    private FamilyStatus status;
    @OneToMany(mappedBy = "customer")
    private List<RentInfo> rentInfo;

    public Customer(String fistName, String lastName, String email, LocalDate dateOfBirth, Gender gender, String nationality, FamilyStatus status, List<RentInfo> rentInfo) {
        this.fistName = fistName;
        this.lastName = lastName;
        this.email = email;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.nationality = nationality;
        this.status = status;
        this.rentInfo = rentInfo;
    }
}
