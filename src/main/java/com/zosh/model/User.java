package com.zosh.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.zosh.dto.RestaurantDto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id ;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public USER_ROLE getRole() {
        return role;
    }

    public void setRole(USER_ROLE role) {
        this.role = role;
    }

    private String fullname;

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    private String email;

    @JsonProperty(access = JsonProperty.Access.AUTO.WRITE_ONLY)
    private String password;

    private USER_ROLE role = USER_ROLE.ROLE_CUSTOMER;

    @JsonIgnore  // whenever we fetch user entity the order list will not get fetched we will build separate API for order list
    @OneToMany(cascade = CascadeType.ALL ,mappedBy = "customer")  // these set the relation between user table and order table
    private List<Order> orders=  new ArrayList<>();


    @ElementCollection
    private List<RestaurantDto> favorites = new ArrayList<>();



    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)    // cascade bcz when the user is deleted all the address related to user also gets deleted
    private List<Address> addresses = new ArrayList<>();
}
