package org.example.addressManagement;

import jakarta.persistence.*;



import java.time.temporal.Temporal;
import java.util.Date;


@Entity
@Table(name = "Address_List")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(length = 50, name = "address_id")
    private int addressId;

    @Column(length = 100, name = "STREET")
    private String street;

    @Column(length = 25, name = "CITY")
    private String city;

    @Column(name = "isOpen")
    private boolean isOpen;

    @Transient
    private double x;


@Column(name = "Added_Date")
    private Date addedDate;

@Column(name = "Image")
    private byte[] image;

    public Address(){
        super();
    }

    public int getAddressId() {
        return addressId;
    }

    public void setAddressId(int addressId) {
        this.addressId = addressId;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public boolean isOpen() {
        return isOpen;
    }

    public void setOpen(boolean open) {
        isOpen = open;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public Date getAddedDate() {
        return addedDate;
    }

    public void setAddedDate(Date addedDate) {
        this.addedDate = addedDate;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    public Address(int addressId, String street, String city, boolean isOpen, double x, Date addedDate){
        super();
        this.addressId = addressId;
        this.street = street;
        this.city = city;
        this.isOpen = isOpen;
        this.x = x;
        this.addedDate = addedDate;

    }



}
