package pt.ipp.isep.dei.Sprint3.ui.gui.menu;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import pt.ipp.isep.dei.Sprint3.controller.UpgradeStationController;
import pt.ipp.isep.dei.Sprint3.domain.Simulator;
import pt.ipp.isep.dei.Sprint3.domain.Station;
import pt.ipp.isep.dei.Sprint3.domain.constants.BuildingTypeEnum;
import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;

/**
 * Manages the user interface for upgrading existing stations by adding or replacing buildings,
 * including station selection, building type selection, and budget validation.
 *
 */
public class UpgradeStationUI {

    /** The main game controller that manages the UI flow. */
    private GameController gameController;

    /** The controller responsible for station upgrade logic. */
    private UpgradeStationController upgradeStationController;

    /** The current simulator instance. */
    private Simulator simulator;

    /** The container for the upgrade station form. */
    @FXML private VBox upgradeStationContainer;

    /** ComboBox for selecting the station to upgrade. */
    @FXML private ComboBox<String> stationCombo;

    /** ComboBox for selecting the building type to add to the station. */
    @FXML private ComboBox<String> buildingCombo;

    /** Label displaying the name of the selected station. */
    @FXML private Label stationNameLabel;

    /** Label displaying the cost of the selected building. */
    @FXML private Label costLabel;

    /** Label displaying the budget status for the upgrade. */
    @FXML private Label budgetLabel;

    /** Label displaying error messages for invalid inputs or actions. */
    @FXML private Label errorMessage;

    /** Button to confirm the station upgrade action. */
    @FXML private Button confirmUpgradeButton;

    /** Button to cancel the upgrade and return to the main view. */
    @FXML private Button cancelButton;

    /**
     * Constructs an UpgradeStationUI.
     *
     * @param simulatorController The controller managing the simulator instance.
     * @param controller The main game controller for UI navigation.
     */
    public UpgradeStationUI(SimulatorController simulatorController, GameController controller) {
        this.gameController = controller;
        this.upgradeStationController = new UpgradeStationController(simulatorController);
    }

    /**
     * Initializes the Upgrade Station UI, setting up event handlers and hiding the form container.
     */
    @FXML
    public void initialize() {
        setupEventHandlers();
        upgradeStationContainer.setVisible(false);
        upgradeStationContainer.setManaged(false);
    }

    /**
     * Displays the upgrade station form and prepares it for user input.
     * Hides the map pane and populates the station selection ComboBox.
     *
     * @throws IllegalStateException If the simulator is not initialized.
     */
    public void handleUpgradeStation() {
        try {
            this.simulator = upgradeStationController.getCurrentSimulator();
            if (simulator == null) {
                throw new IllegalStateException("No simulator initialized! Please select a simulator.");
            }
            gameController.getMapPane().setVisible(false);
            gameController.getUpgradeStationContainer().setVisible(true);
            gameController.getUpgradeStationContainer().setManaged(true);
            errorMessage.setText("");
            setupFormFields();
        } catch (IllegalStateException e) {
            gameController.showAlert("Error", e.getMessage());
            returnToMainView();
        }
    }

    /**
     * Populates the station ComboBox with available stations and resets form fields.
     *
     * @throws IllegalStateException If the simulator is not initialized.
     */
    private void setupFormFields() {
        try {
            simulator = upgradeStationController.getCurrentSimulator();
            if (simulator == null) {
                throw new IllegalStateException("Simulator not initialized");
            }
            stationCombo.getItems().clear();
            for (Station station : simulator.getStations()) {
                if (station != null) {
                    stationCombo.getItems().add(station.toString());
                }
            }
            if (stationCombo.getItems().isEmpty()) {
                stationNameLabel.setText("Station: (No stations available)");
                confirmUpgradeButton.setDisable(true);
            } else {
                stationNameLabel.setText("Station: (Select a station to upgrade)");
            }
            buildingCombo.getItems().clear();
            buildingCombo.setDisable(true);
            confirmUpgradeButton.setDisable(true);
            costLabel.setText("Cost: (Select station and building)");
            budgetLabel.setText("Budget Check: (Select station and building)");
            budgetLabel.getStyleClass().removeAll("sufficient", "insufficient");
        } catch (IllegalStateException e) {
            gameController.showAlert("Error", e.getMessage());
            stationNameLabel.setText("Station: (Simulator not initialized)");
            confirmUpgradeButton.setDisable(true);
            buildingCombo.setDisable(true);
        }
    }

    /**
     * Sets up event listeners for the ComboBoxes and buttons to handle user interactions.
     */
    private void setupEventHandlers() {
        if (stationCombo != null) {
            stationCombo.valueProperty().addListener((obs, oldVal, newVal) -> handleSelectStation());
        }
        if (buildingCombo != null) {
            buildingCombo.valueProperty().addListener((obs, oldVal, newVal) -> updateCostAndBudget());
        }
        if (confirmUpgradeButton != null) {
            confirmUpgradeButton.setOnAction(e -> handlePurchase());
        }
        if (cancelButton != null) {
            cancelButton.setOnAction(e -> handleCancel());
        }
    }

    /**
     * Handles the selection of a station, populating the building ComboBox with available upgrades.
     */
    public void handleSelectStation() {
        try {
            String selectedStation = stationCombo.getValue();
            if (selectedStation == null) {
                stationNameLabel.setText("Station: (Select a station to upgrade)");
                confirmUpgradeButton.setDisable(true);
                buildingCombo.setDisable(true);
                buildingCombo.getItems().clear();
                errorMessage.setText("");
                return;
            }

            stationNameLabel.setText("Station: " + selectedStation);
            Station station = simulator.getStations().stream()
                    .filter(s -> s.toString().equals(selectedStation))
                    .findFirst().orElse(null);

            if (station == null) {
                errorMessage.setText("Invalid station selection.");
                return;
            }

            upgradeStationController.setSelectedStation(station);

            buildingCombo.getItems().clear();
            for (BuildingTypeEnum building : upgradeStationController.getAvailableBuildingsToAdd()) {
                if (building != null) {
                    buildingCombo.getItems().add(building.name());
                }
            }

            if (buildingCombo.getItems().isEmpty()) {
                errorMessage.setText("No buildings available to add to this station.");
                buildingCombo.setDisable(true);
                confirmUpgradeButton.setDisable(true);
            } else {
                buildingCombo.setDisable(false);
                errorMessage.setText("");
            }

            costLabel.setText("Cost: (Select building)");
            budgetLabel.setText("Budget Check: (Select building)");
            budgetLabel.getStyleClass().removeAll("sufficient", "insufficient");
            confirmUpgradeButton.setDisable(true);

        } catch (Exception e) {
            errorMessage.setText("Error selecting station: " + e.getMessage());
            buildingCombo.setDisable(true);
            confirmUpgradeButton.setDisable(true);
        }
    }

    /**
     * Updates the cost and budget labels based on the selected building type.
     */
    private void updateCostAndBudget() {
        try {
            String selectedStation = stationCombo.getValue();
            String selectedBuilding = buildingCombo.getValue();

            if (selectedStation == null || selectedBuilding == null) {
                costLabel.setText("Cost: (Select station and building)");
                budgetLabel.setText("Budget Check: (Select station and building)");
                confirmUpgradeButton.setDisable(true);
                return;
            }

            BuildingTypeEnum building = BuildingTypeEnum.valueOf(selectedBuilding);
            double cost = building.getCost();
            costLabel.setText(String.format("Cost: $%.2f", cost));
            boolean hasBudget = simulator.getCurrentBudget() >= cost;

            if (hasBudget) {
                budgetLabel.setText(String.format("Budget Check: Sufficient (Cost: $%.2f)", cost));
                budgetLabel.getStyleClass().remove("insufficient");
                budgetLabel.getStyleClass().add("sufficient");
                confirmUpgradeButton.setDisable(false);
            } else {
                budgetLabel.setText(String.format("Budget Check: Insufficient (Cost: $%.2f)", cost));
                budgetLabel.getStyleClass().remove("sufficient");
                budgetLabel.getStyleClass().add("insufficient");
                confirmUpgradeButton.setDisable(true);
            }

            errorMessage.setText("");

        } catch (Exception e) {
            errorMessage.setText("Error: " + e.getMessage());
            confirmUpgradeButton.setDisable(true);
        }
    }

    /**
     * Handles the purchase of a building upgrade for the selected station.
     * Updates the simulator and UI upon successful upgrade.
     */
    public void handlePurchase() {
        try {
            String selectedStation = stationCombo.getValue();
            String selectedBuilding = buildingCombo.getValue();
            if (selectedStation == null || selectedBuilding == null) {
                errorMessage.setText("Please select both a station and a building.");
                return;
            }

            BuildingTypeEnum building = BuildingTypeEnum.valueOf(selectedBuilding);

            boolean success = upgradeStationController.addBuildingToSelectedStation(building);
            if (success) {
                BuildingTypeEnum replaced = building.getReplacesBuildings();
                boolean isReplacement = replaced != null &&
                        simulator.getStations().stream()
                                .filter(station -> station.equals(upgradeStationController.getSelectedStation()))
                                .flatMap(station -> station.getExistingBuildings().stream())
                                .anyMatch(b -> b.getType() == replaced);

                if (isReplacement) {
                    errorMessage.setText(String.format("Building %s added, replacing %s.",
                            building.getName(), replaced.getName()));
                } else {
                    errorMessage.setText("Building " + building.getName() + " added successfully!");
                }

                simulator.saveSimulator();
                updateUIAfterUpgrade();
                returnToMainView();
            } else {
                errorMessage.setText("Could not add building: Insufficient budget.");
            }
        } catch (Exception e) {
            errorMessage.setText("Error during upgrade: " + e.getMessage());
        }
    }

    /**
     * Cancels the upgrade operation and returns to the main game view.
     */
    public void handleCancel() {
        returnToMainView();
    }

    /**
     * Returns the UI to the main game view, hiding the upgrade station form and updating the grid.
     */
    private void returnToMainView() {
        if (upgradeStationContainer != null) {
            upgradeStationContainer.setVisible(false);
            upgradeStationContainer.setManaged(false);
        }
        if (gameController != null && gameController.getGridViewController() != null) {
            gameController.getGridViewController().updateGrid();
        }
        gameController.getMapPane().setVisible(true);
        clearFormFields();
    }

    /**
     * Clears all form fields and resets labels to their default state.
     */
    private void clearFormFields() {
        stationCombo.getSelectionModel().clearSelection();
        buildingCombo.getSelectionModel().clearSelection();
        stationNameLabel.setText("Station: (Select a station to upgrade)");
        costLabel.setText("Cost: (Select station and building)");
        budgetLabel.setText("Budget Check: (Select station and building)");
        budgetLabel.getStyleClass().removeAll("sufficient", "insufficient");
        errorMessage.setText("");
        confirmUpgradeButton.setDisable(true);
        buildingCombo.setDisable(true);
    }

    /**
     * Updates the UI after a successful station upgrade, refreshing the budget and year display.
     */
    private void updateUIAfterUpgrade() {
        try {
            if (gameController != null && gameController.getInfoLabel() != null) {
                Label infoLabel = gameController.getInfoLabel();
                infoLabel.setText(String.format("Current Year: %d  Current Budget: $%.2f",
                        simulator.getCurrentYear(), simulator.getCurrentBudget()));
            }
        } catch (Exception e) {
            if (gameController != null) {
                gameController.showAlert("Error", e.getMessage());
            }
        }
    }
}