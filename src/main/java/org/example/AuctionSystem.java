package org.example;

import java.io.Serializable;
import java.util.Comparator;

//can be tested without the GUI.
public class AuctionSystem implements Serializable {

    private final MyList<AuctionLot> lots = new MyList<>();
    private final MyList<Bidder> bidders = new MyList<>();
    private final HashTable<AuctionLot> lotTable = new HashTable<>(101);
    private final HashTable<Bidder> bidderTable = new HashTable<>(101);
    private int nextLotId = 1;
    private int nextBidderId = 1;

    public MyList<AuctionLot> getLots() {
        return lots;
    }

    public MyList<Bidder> getBidders() {
        return bidders;
    }

    public AuctionLot findLot(int id) {
        return lotTable.get(id);
    }

    public Bidder findBidder(int id) {
        return bidderTable.get(id);
    }

    //sorting options
    public static final Comparator<AuctionLot> BY_TITLE =
            (a, b) -> a.getTitle().compareToIgnoreCase(b.getTitle());
    public static final Comparator<AuctionLot> BY_TYPE =
            (a, b) -> a.getType().compareToIgnoreCase(b.getType());
    public static final Comparator<AuctionLot> BY_YEAR_ASC =
            (a, b) -> a.getYear() - b.getYear();
    public static final Comparator<AuctionLot> BY_YEAR_DESC =
            (a, b) -> b.getYear() - a.getYear();

    //LOT METHODS
    // TODO: sellLot,
    public AuctionLot addLot(String title, String description, String type,
                             int year, double price, String imageUrl) {
        AuctionLot lot = new AuctionLot(nextLotId++, title, description, type, year, price, imageUrl);
        lots.add(lot);
        lotTable.put(lot.getId(), lot);
        return lot;
    }

    public void editLot(int id, String title, String description, String type,
                        int year, double price, String imageUrl) {
        AuctionLot lot = findLot(id);
        lot.setTitle(title);
        lot.setDescription(description);
        lot.setType(type);
        lot.setYear(year);
        lot.setAskingPrice(price);
        lot.setImageUrl(imageUrl);
    }

    public MyList<AuctionLot> searchLots(String name, String type, Integer year,
                                         String keyword, Comparator<AuctionLot> order) {
        MyList<AuctionLot> results = new MyList<>();
        for (AuctionLot lot : lots) {
            if (matches(lot.getTitle(), name)
                    && matches(lot.getType(), type)
                    && matches(lot.getDescription(), keyword)
                    && (year == null || lot.getYear() == year)) {
                results.add(lot);
            }
        }
        Sorter.sort(results, order);
        return results;
    }

    private boolean matches(String text, String search) {
        return text.toLowerCase().contains(search.toLowerCase());
    }

    public boolean withdrawLot(int id) {
        AuctionLot lot = findLot(id);
        if (lot == null || lot.isSold()) {
            return false;
        }
        // Remove this lots bids from each bidder's history
        for (Bid bid : lot.getBids()) {
            bid.getBidder().getBids().remove(bid);
        }
        lots.remove(lot);
        lotTable.remove(id);
        return true;
    }

    // BIDDER METHODS -  Meant to be Darraghs
    // TODO: searchBidders
    public Bidder addBidder(String name, String address, String telephone, String email) {
        Bidder bidder = new Bidder(nextBidderId++, name, address, telephone, email);
        bidders.add(bidder); //puts in list
        bidderTable.put(bidder.getId(), bidder); //puts in hash table
        return bidder;
    }

    public void editBidder(int id, String name, String address, String telephone, String email) {
        Bidder bidder = findBidder(id);
        bidder.setName(name);
        bidder.setAddress(address);
        bidder.setTelephone(telephone);
        bidder.setEmail(email); //all setters replace old details with new
    }
    // TODO: addBid, withdrawBid
}