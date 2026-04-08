package entity;

import jakarta.persistence.*;
import lombok.*;

import javax.management.Descriptor;
import java.math.BigDecimal;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Table(name = "houses")
@Getter
@Setter
public class House {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "house_gen")
    @SequenceGenerator(name = "house_gen",sequenceName = "house_seq",allocationSize = 1)
    private Long id;
    @Column(name = "house_type")
    private String houseType;
    private BigDecimal price;
    private Boolean rating;
    private String description;
    private int room;
    private Boolean furniture;
    @OneToOne
    @JoinColumn(name = "address_id")
    private Address address;
    @ManyToOne
    @JoinColumn(name = "owner_id")
    private Owner owner;

    public House(String houseType, BigDecimal price, Boolean rating, String description, int room, Boolean furniture, Address address, Owner owner) {
        this.houseType = houseType;
        this.price = price;
        this.rating = rating;
        this.description = description;
        this.room = room;
        this.furniture = furniture;
        this.address = address;
        this.owner = owner;
    }
}
