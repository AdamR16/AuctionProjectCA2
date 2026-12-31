package org.example;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Bid implements Serializable {

    private Bidder bidder;
    private AuctionLot lot;
    private double amount;
    private LocalDateTime time;
    private boolean accepted;

    public Bid(Bidder bidder, AuctionLot lot, double amount, LocalDateTime time) {
        this.bidder = bidder;
        this.lot = lot;
        this.amount = amount;
        this.time = time;
    }

    public Bidder getBidder() {
        return bidder;
    }

    public void setBidder(Bidder bidder) {
        this.bidder = bidder;
    }

    public AuctionLot getLot() {
        return lot;
    }

    public void setLot(AuctionLot lot) {
        this.lot = lot;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public boolean isAccepted() {
        return accepted;
    }

    public void setAccepted(boolean accepted) {
        this.accepted = accepted;
    }
}
