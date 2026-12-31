package org.example;

import java.io.Serializable;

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

    // TODO: addLot, editLot, withdrawLot, sellLot, searchLots
    // TODO: addBidder, editBidder, searchBidders
    // TODO: addBid, withdrawBid
}
