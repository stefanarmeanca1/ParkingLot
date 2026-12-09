package org.example.parkingLot.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "users")
public class User
{
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @OneToMany(mappedBy = "owner", orphanRemoval = true)
    private List<Car> cars = new ArrayList<>();

    @NotBlank(message = "Password is required!")
    @Size(min = 64, max = 64, message = "Password must contain exactly 64 characters!")
    @Column(name = "password", nullable = false, length = 64)
    private String password;

    @NotBlank(message = "Email is required!")
    @Email(message = "Invalid email address!")
    @Size(max = 255, message = "Email field can't be over 255 characters!")
    @Column(name = "email", nullable = false, length = 255)
    private String email;

    @NotBlank(message = "Username is required!")
    @Size(max = 50, message = "Username field can't be over 50 characters!")
    @Column(name = "username", nullable = false, unique = true, length = 50)
    private String username;

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public List<Car> getCars() { return cars; }
    public void setCars(List<Car> cars) { this.cars = cars; }

    public Long getId() {
        return id;
    }
    public void setId(Long id) { this.id = id; }
}