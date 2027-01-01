package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AuctionTests {

    @Test
    void hashTableHandlesCollisions() {
        HashTable<String> table = new HashTable<>(1); // one slot, so they collide,shouldmake chain

        table.put(1, "chair");
        table.put(2, "vase");

        assertEquals("chair", table.get(1));
        assertEquals("vase", table.get(2));

        table.remove(1);

        assertNull(table.get(1));
        assertEquals("vase", table.get(2));
    }

    @Test
    void editLotChangesDetails() {
        AuctionSystem system = new AuctionSystem();
        AuctionLot lot = system.addLot("Vase", "Blue", "ceramics", 1750, 50, "");

        system.editLot(lot.getId(), "Red vase", "Red", "ceramics", 1760, 75, "");

        assertEquals("Red vase", lot.getTitle());
        assertEquals(1760, lot.getYear());
        assertEquals(75, lot.getAskingPrice());
    }

    @Test
    void searchFindsMatchesSortedByYear() {
        AuctionSystem system = new AuctionSystem();
        AuctionLot newer = system.addLot("Oak chair", "Carved", "furniture", 1890, 100, "");
        AuctionLot older = system.addLot("Armchair", "Leather", "furniture", 1820, 200, "");
        system.addLot("Vase", "Blue", "ceramics", 1750, 50, "");

        MyList<AuctionLot> results =
                system.searchLots("CHAIR", "", null, "", AuctionSystem.BY_YEAR_ASC);

        assertEquals(2, results.size());
        assertSame(older, results.get(0));
        assertSame(newer, results.get(1));
    }

    @Test
    void withdrawLotRemovesIt() {
        AuctionSystem system = new AuctionSystem();
        AuctionLot lot = system.addLot("Vase", "Blue", "ceramics", 1750, 50, "");

        assertTrue(system.withdrawLot(lot.getId()));

        assertNull(system.findLot(lot.getId()));
        assertEquals(0, system.getLots().size());
    }
}