package org.example.parkingLot.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "cars")
public class Car
{
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @NotBlank(message = "Parking spot is required!")
    @Size(max = 10, message = "Parking Spot can't be over 10 characters!")
    @Column(nullable = false, length = 10)
    private String parkingSpot;

    @NotBlank(message = "License plate is required!")
    @Size(max = 15, message = "License plate can't be over 15 characters!")
    @Column(nullable = false, length = 15)
    private String licensePlate;

    @NotNull(message = "Car must have an owner!")
    @ManyToOne(optional = false)
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    @OneToOne(mappedBy ="car", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private CarPicture picture;

    public CarPicture getPicture() { return picture; }
    public void setPicture(CarPicture picture) { this.picture = picture; }

    public User getOwner() { return owner; }
    public void setOwner(User owner) { this.owner = owner; }

    public String getParkingSpot() { return parkingSpot; }
    public void setParkingSpot(String parkingSpot) { this.parkingSpot = parkingSpot; }

    public String getLicensePlate() { return licensePlate; }
    public void setLicensePlate(String licensePlate) { this.licensePlate = licensePlate; }

    public Long getId() {
        return id;
    }
    public void setId(Long id) { this.id = id; }
}