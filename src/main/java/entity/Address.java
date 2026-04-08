package entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@ToString(exclude = "agency")
@Entity
@Table (name = "addressies")
@NoArgsConstructor
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "address_gen")
    @SequenceGenerator(name = "address_gen",sequenceName = "address_seq",allocationSize = 1)
    private Long id;
    private String city;
    private String region;
    private String street;
    @OneToOne
    @JoinColumn(name = "agency_id",unique = true)
    private Agency agency;
    public Address(String city, String region, String street) {
        this.city = city;
        this.region = region;
        this.street = street;
    }
}
