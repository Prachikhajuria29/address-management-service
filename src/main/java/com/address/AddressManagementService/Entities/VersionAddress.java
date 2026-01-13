package com.address.AddressManagementService.Entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "version_address")
public class VersionAddress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String street;
    private String city;
    private String state;
    private String country;
    private String postalCode;

    // ✅ Prevent JSON recursion by marking as back reference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "main_address_id")
    @JsonBackReference
    private MainAddress mainAddress;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }

    public MainAddress getMainAddress() { return mainAddress; }
    public void setMainAddress(MainAddress mainAddress) { this.mainAddress = mainAddress; }
}
