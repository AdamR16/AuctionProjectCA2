package org.example;

import java.io.Serializable;
import java.time.LocalDateTime;

public class AuctionLot implements Serializable {

    private int id;
    private String title;
    private String description;
    private String type;
    private int year;
    private double askingPrice;
    private String imageUrl;
    private boolean sold;
    private double finalPrice;
    private LocalDateTime saleDate;

    private final MyList<Bid> bids = new MyList<>();

    public AuctionLot(int id, String title, String description, String type, int year, double askingPrice, String imageUrl) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.type = type;
        this.year = year;
        this.askingPrice = askingPrice;
        this.imageUrl = imageUrl;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getAskingPrice() {
        return askingPrice;
    }

    public void setAskingPrice(double askingPrice) {
        this.askingPrice = askingPrice;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public boolean isSold() {
        return sold;
    }

    public void setSold(boolean sold) {
        this.sold = sold;
    }

    public double getFinalPrice() {
        return finalPrice;
    }

    public void setFinalPrice(double finalPrice) {
        this.finalPrice = finalPrice;
    }

    public LocalDateTime getSaleDate() {
        return saleDate;
    }

    public void setSaleDate(LocalDateTime saleDate) {
        this.saleDate = saleDate;
    }

    public MyList<Bid> getBids() {
        return bids;
    }

    @Override
    public String toString() {
        return title + " (" + year + ")";
    }
}