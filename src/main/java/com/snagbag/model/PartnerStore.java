package com.snagbag.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "partner_store")
public class PartnerStore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name must not be blank")
    @Size(
            min = 3,
            max = 50,
            message = "Name must contain between 3 and 50 characters"
    )
    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @NotBlank(message = "City must not be blank")
    @Size(
            min = 3,
            max = 50,
            message = "City must contain between 3 and 50 characters"
    )
    @Column(name = "city", nullable = false, length = 50)
    private String city;

    @NotBlank(message = "Street must not be blank")
    @Size(
            min = 3,
            max = 50,
            message = "Street must contain between 3 and 50 characters"
    )
    @Column(name = "street", nullable = false, length = 50)
    private String street;

    @NotBlank(message = "Email must not be blank")
    @Email
    @Size(
            max = 150,
            message = "Email can have a maximum length of 150 characters"
    )
    @Column(name = "email", nullable = false, unique = true, length = 150)
    private String email;

    @NotNull
    @Column(name = "opening_time", nullable = false)
    private LocalTime openingTime;

    @NotNull
    @Column(name = "closing_time", nullable = false)
    private LocalTime closingTime;

    @OneToMany(mappedBy = "store")
    @JsonIgnore
    private List<SurpriseBag> bags = new ArrayList<>();

    public PartnerStore() {

    }

    public PartnerStore(Long id, String name, String city, String street, String email, LocalTime openingTime, LocalTime closingTime) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.street = street;
        this.email = email;
        this.openingTime = openingTime;
        this.closingTime = closingTime;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalTime getOpeningTime() {
        return openingTime;
    }

    public void setOpeningTime(LocalTime openingTime) {
        this.openingTime = openingTime;
    }

    public LocalTime getClosingTime() {
        return closingTime;
    }

    public void setClosingTime(LocalTime closingTime) {
        this.closingTime = closingTime;
    }

    public List<SurpriseBag> getBags() {
        return bags;
    }

    public void setBags(List<SurpriseBag> bags) {
        this.bags = bags;
    }
}
