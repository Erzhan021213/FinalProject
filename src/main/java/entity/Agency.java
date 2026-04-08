package entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(exclude = {"address", "owners", "rents"})
@Entity
@Table (name = "agencies")
public class Agency {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "agency_gen")
    @SequenceGenerator(name = "agency_gen",sequenceName = "agency_seq",allocationSize = 1)
    private Long id;
    private String name;
    @Column(name = "phone_number",unique = true,length = 13)
    private String phoneNumber;
    @OneToOne(mappedBy = "agency",cascade = CascadeType.ALL)
    private Address address;
    @ManyToMany
    @JoinTable(
            name = "agency_owner",
            joinColumns = @JoinColumn(name = "agency_id"),
            inverseJoinColumns = @JoinColumn(name = "owner_id")
    )
    private List<Owner> owners;
    @OneToMany(mappedBy = "agency", cascade = CascadeType.REMOVE)
    private List<RentInfo> rents;

    public Agency(String name, String phoneNumber, Address address) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.address = address;
        address.setAgency(this);
    }

}
