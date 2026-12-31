package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MainController {

    private final AuctionSystem system = new AuctionSystem();

    @FXML
    private Label statusLabel;

    @FXML
    private void initialize() {
        statusLabel.setText("Ready");
    }
}
