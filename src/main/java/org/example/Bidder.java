package org.example;

import java.io.Serializable;

public class Bidder implements Serializable {

    private int id;
    private String name;
    private String address;
    private String telephone;
    private String email;

    private final MyList<Bid> bids = new MyList<>();

    public Bidder(int id, String name, String address, String telephone, String email) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.telephone = telephone;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public MyList<Bid> getBids() {
        return bids;
    }

    @Override
    public String toString() {
        return name;
    }
}
