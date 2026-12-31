package org.example;

import java.io.File;
import java.io.IOException;

public class SaveLoad {

    public static void save(AuctionSystem system, File file) throws IOException {
        // TODO: ObjectOutputStream
    }

    public static AuctionSystem load(File file) throws IOException, ClassNotFoundException {
        return new AuctionSystem(); // TODO: ObjectInputStream
    }
}
