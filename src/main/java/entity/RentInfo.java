package entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "rent_info")
@Entity
@ToString(exclude = "agency")
public class RentInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "rentInfo_gen")
    @SequenceGenerator(name = "rentInfo_gen", sequenceName = "rentInfo_seq", allocationSize = 1)
    private Long id;
    private LocalDate checkIn;
    private LocalDate checkOut;
    @ManyToOne
    @JoinColumn(name = "agency_id")
    private Agency agency;
    @ManyToOne
    @JoinColumn(name = "owner_id")
    private Owner owner;
    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    public RentInfo(LocalDate checkIn, LocalDate checkOut, Agency agency, Owner owner, Customer customer) {
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.agency = agency;
        this.owner = owner;
        this.customer = customer;
    }
}
