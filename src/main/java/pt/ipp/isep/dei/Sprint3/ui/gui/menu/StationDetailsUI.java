package pt.ipp.isep.dei.Sprint3.ui.gui.menu;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import pt.ipp.isep.dei.Sprint3.controller.StationDetailsController;
import pt.ipp.isep.dei.Sprint3.domain.*;
import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class StationDetailsUI implements Initializable {

    private final GameController gameController;
    private final StationDetailsController stationDetailsController;

    private Simulator simulator;

    @FXML private VBox detailsBox;
    @FXML private ListView<Station> stationListView;
    @FXML private Label emptyListMessage;
    @FXML private Label nameLabel;
    @FXML private Label typeLabel;
    @FXML private Label centerLabel;
    @FXML private Label radiusLabel;
    @FXML private Label costLabel;
    @FXML private VBox buildingsListBox;
    @FXML private VBox generatedCargoListBox;
    @FXML private VBox demandedCargoListBox;
    @FXML private Button backButton;

    public StationDetailsUI(SimulatorController simulatorController, GameController gameController) {
        this.gameController = gameController;
        this.stationDetailsController = new StationDetailsController(simulatorController);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        stationListView.setVisible(false);
        stationListView.setManaged(false);
        detailsBox.setVisible(false);
        detailsBox.setManaged(false);
        emptyListMessage.setVisible(false);
        emptyListMessage.setManaged(false);
        backButton.setVisible(false);
        backButton.setManaged(false);

        stationListView.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Station station, boolean empty) {
                super.updateItem(station, empty);
                setText(empty || station == null ? null : station.getName());
            }
        });

        stationListView.getSelectionModel().selectedItemProperty().addListener((obs, oldStation, newStation) -> {
            if (newStation != null) {
                showStationDetails(newStation);
                stationListView.setVisible(false);
                stationListView.setManaged(false);
                detailsBox.setVisible(true);
                detailsBox.setManaged(true);
            } else {
                clearDetails();
                detailsBox.setVisible(false);
                detailsBox.setManaged(false);
                stationListView.setVisible(true);
                stationListView.setManaged(true);
            }
        });

        backButton.setOnAction(e -> handleBackButton());
    }

    public void handleSeeStations() {
        try {
            this.simulator = stationDetailsController.getCurrentSimulator();
            if (this.simulator == null) {
                throw new IllegalStateException("No simulator initialized! Please select a simulator.");
            }

            gameController.getMapPane().setVisible(false);
            gameController.getMapPane().setManaged(false);

            gameController.getStationDetailsContainer().setVisible(true);
            gameController.getStationDetailsContainer().setManaged(true);

            showStationDetailsView();

            stationListView.getSelectionModel().clearSelection();
            clearDetails();
            detailsBox.setVisible(false);
            detailsBox.setManaged(false);
            stationListView.setVisible(true);
            stationListView.setManaged(true);
            backButton.setVisible(true);
            backButton.setManaged(true);

        } catch (IllegalStateException e) {
            gameController.showAlert("Error", e.getMessage());
            returnToMainView();
        }
    }


    private void showStationDetailsView() {
        List<Station> stations = stationDetailsController.getStationList();

        stationListView.getItems().setAll(stations);

        emptyListMessage.setVisible(false);
        emptyListMessage.setManaged(false);
        stationListView.setVisible(false);
        stationListView.setManaged(false);
        detailsBox.setVisible(false);
        detailsBox.setManaged(false);

        backButton.setVisible(true);
        backButton.setManaged(true);

        if (stations.isEmpty()) {
            emptyListMessage.setVisible(true);
            emptyListMessage.setManaged(true);
        } else {
            stationListView.setVisible(true);
            stationListView.setManaged(true);
            stationListView.getSelectionModel().clearSelection();
            clearDetails();
        }
    }

    private void handleBackButton() {
        emptyListMessage.setVisible(false);
        emptyListMessage.setManaged(false);
        stationListView.setVisible(false);
        stationListView.setManaged(false);
        detailsBox.setVisible(false);
        detailsBox.setManaged(false);
        backButton.setVisible(false);
        backButton.setManaged(false);

        returnToMainView();
    }

    private void showStationDetails(Station station) {
        nameLabel.setText(station.getName());
        typeLabel.setText(station.getType().toString());
        centerLabel.setText(station.getCenterString());
        radiusLabel.setText(String.valueOf(station.getEconomicRadius()));
        costLabel.setText(String.format("%.2f", (double) station.getBuildingCost()));

        buildingsListBox.getChildren().setAll(
                station.getExistingBuildings().stream()
                        .map(b -> {
                            Label l = new Label(b.toString());
                            l.setStyle("-fx-font-size: 16px;");
                            return l;
                        })
                        .collect(Collectors.toList())
        );
        generatedCargoListBox.getChildren().setAll(
                station.getSupplyCargo().toList().stream()
                        .map(c -> {
                            Label l = new Label(c.toString());
                            l.setStyle("-fx-font-size: 16px;");
                            return l;
                        })
                        .collect(Collectors.toList())
        );
        demandedCargoListBox.getChildren().setAll(
                station.getDemand().stream()
                        .map(c -> {
                            Label l = new Label(c.toString());
                            l.setStyle("-fx-font-size: 16px;");
                            return l;
                        })
                        .collect(Collectors.toList())
        );
    }

    private void clearDetails() {
        nameLabel.setText("-");
        typeLabel.setText("-");
        centerLabel.setText("-");
        radiusLabel.setText("-");
        costLabel.setText("-");
        buildingsListBox.getChildren().clear();
        generatedCargoListBox.getChildren().clear();
        demandedCargoListBox.getChildren().clear();
    }

    private void returnToMainView() {
        gameController.getStationDetailsContainer().setVisible(false);
        gameController.getStationDetailsContainer().setManaged(false);
        gameController.getStationDetailsContainer().toBack();

        gameController.getMapPane().setVisible(true);
        gameController.getMapPane().setManaged(true);
        gameController.getMapPane().toFront();
        gameController.getMapPane().requestFocus();
    }
}