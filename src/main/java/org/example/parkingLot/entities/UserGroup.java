package org.example.parkingLot.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "usergroups")
public class UserGroup
{
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id", nullable = false)
    private Long id;

    @NotBlank
    @Size(max = 50)
    @Column(name = "username", nullable = false, length = 50)
    private String username;

    @NotBlank
    @Pattern(regexp = "READ_CARS|WRITE_CARS|READ_USERS|WRITE_USERS")
    @Column(name = "usergroup", nullable = false, length = 50)
    private String userGroup;

    public String getUserGroup() { return userGroup; }
    public void setUserGroup(String userGroup) { this.userGroup = userGroup; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
}