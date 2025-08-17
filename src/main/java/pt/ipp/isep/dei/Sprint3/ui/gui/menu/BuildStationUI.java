package pt.ipp.isep.dei.Sprint3.ui.gui.menu;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import pt.ipp.isep.dei.Sprint3.controller.BuildStationController;
import pt.ipp.isep.dei.Sprint3.domain.Simulator;
import pt.ipp.isep.dei.Sprint3.domain.constants.StationTypeEnum;
import pt.ipp.isep.dei.Sprint3.domain.constants.StationCenterEnum;
import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * Manages the user interface for building a new station, including input validation,
 * station type and center selection, and budget checking.
 *
 */
public class BuildStationUI implements Initializable {

    /** The main game controller that manages the UI flow. */
    private final GameController controller;

    /** The controller responsible for station-building logic. */
    private final BuildStationController stationController;

    /** The current simulator instance. */
    private Simulator simulator;

    /** The container for the build station form. */
    @FXML private VBox buildStationContainer;

    /** Text field for entering the X coordinate of the station. */
    @FXML private TextField xField;

    /** Text field for entering the Y coordinate of the station. */
    @FXML private TextField yField;

    /** ComboBox for selecting the station type. */
    @FXML private ComboBox<String> typeCombo;

    /** ComboBox for selecting the station center type (enabled only for STATION type). */
    @FXML private ComboBox<String> centerCombo;

    /** Label displaying the generated station name based on coordinates. */
    @FXML private Label nameLabel;

    /** Label displaying budget status for building the station. */
    @FXML private Label budgetLabel;

    /** Button to confirm the station build action. */
    @FXML private Button confirmBuildButton;

    /** Button to cancel the station build action and return to the main view. */
    @FXML private Button cancelButton;

    /** Label displaying error messages for invalid inputs or actions. */
    @FXML private Label errorMessage;

    /**
     * Constructs a BuildStationUI.
     *
     * @param simulatorController The controller managing the simulator instance.
     * @param controller The main game controller for UI navigation.
     */
    public BuildStationUI(SimulatorController simulatorController, GameController controller) {
        this.controller = controller;
        this.stationController = new BuildStationController(simulatorController);
    }

    /**
     * Initializes the Build Station UI, setting up form fields and event handlers.
     * The build station container is initially hidden.
     *
     * @param url The location used to resolve relative paths for the root object.
     * @param resourceBundle The resources used to localize the root object.
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        if (buildStationContainer != null) {
            buildStationContainer.setVisible(false);
            buildStationContainer.setManaged(false);
        }
        setupFormFields();
        setupEventHandlers();
    }

    /**
     * Displays the build station form and prepares it for user input.
     * Hides other UI elements and shows the map pane.
     *
     * @throws IllegalStateException If the simulator or build station container is not initialized.
     */
    public void handleBuildStation() {
        try {
            this.simulator = this.stationController.getCurrentSimulator();
            if (simulator == null) {
                throw new IllegalStateException("No simulator initialized! Please select a simulator.");
            }
            if (buildStationContainer == null) {
                throw new IllegalStateException("Build station container not injected from FXML");
            }
            VBox buildContainer = controller.getBuildStationContainer();
            if (buildContainer != null) {
                buildContainer.setVisible(true);
                buildContainer.setManaged(true);
            }
            if (buildStationContainer != null) {
                buildStationContainer.setVisible(true);
                buildStationContainer.setManaged(true);
            }

            errorMessage.setText("");
            updateFormFields();
        } catch (IllegalStateException e) {
            controller.showAlert("Error", e.getMessage());
            returnToMainView();
        }
    }

    /**
     * Populates the station type and center ComboBoxes with available options.
     */
    private void setupFormFields() {
        for (StationTypeEnum type : StationTypeEnum.values()) {
            typeCombo.getItems().add(type.getName());
        }
        for (StationCenterEnum center : StationCenterEnum.values()) {
            centerCombo.getItems().add(center.name());
        }
    }

    /**
     * Updates the prompt text for coordinate fields based on the simulator's grid size.
     *
     * @throws IllegalStateException If the simulator is not initialized.
     */
    private void updateFormFields() {
        try {
            this.simulator = stationController.getCurrentSimulator();
            if (this.simulator == null) {
                throw new IllegalStateException("Simulator not initialized");
            }
            xField.setPromptText("X Coordinate (0-" + (simulator.getGrid().getSizeX() - 1) + ")");
            yField.setPromptText("Y Coordinate (0-" + (simulator.getGrid().getSizeY() - 1) + ")");
        } catch (IllegalStateException e) {
            controller.showAlert("Error", e.getMessage());
            xField.setPromptText("X Coordinate (N/A)");
            yField.setPromptText("Y Coordinate (N/A)");
        }
    }

    /**
     * Sets up event listeners for form fields and buttons to handle user interactions.
     * Updates budget and station name dynamically based on user input.
     */
    private void setupEventHandlers() {
        typeCombo.valueProperty().addListener((obs, oldVal, newVal) -> {
            try {
                if (newVal == null) {
                    centerCombo.setDisable(true);
                    budgetLabel.setText("Budget Check: (Select a station type)");
                    budgetLabel.getStyleClass().removeAll("sufficient", "insufficient");
                    nameLabel.setText("Station Name: (Enter valid coordinates)");
                    return;
                }
                StationTypeEnum type = stationController.getStationType(newVal);
                stationController.keepStationType(type);
                centerCombo.setDisable(!type.equals(StationTypeEnum.STATION));
                updateBudgetCheck(type);
                updateStationName();
            } catch (IllegalArgumentException e) {
                controller.showAlert("Error", e.getMessage());
            }
        });

        xField.textProperty().addListener((obs, oldVal, newVal) -> {
            updateStationName();
        });
        yField.textProperty().addListener((obs, oldVal, newVal) -> {
            updateStationName();
        });

        confirmBuildButton.setOnAction(e -> {
            handleConfirmBuild();
        });
        cancelButton.setOnAction(e -> {
            returnToMainView();
        });
    }

    /**
     * Handles the confirmation of building a station.
     * Validates input, checks budget and location availability, and updates the simulator.
     *
     * @throws NumberFormatException If the coordinate inputs are not valid integers.
     * @throws IllegalStateException If the simulator is not initialized.
     * @throws IllegalArgumentException If the map or location is invalid.
     */
    public void handleConfirmBuild() {
        try {
            this.stationController.getCurrentSimulator();

            int x = Integer.parseInt(xField.getText());
            int y = Integer.parseInt(yField.getText());
            if (!stationController.checksIfLocationIsAvailable(x, y)) {
                errorMessage.setText("Location is not available!");
                return;
            }
            if (typeCombo.getValue() == null) {
                errorMessage.setText("Select a station type!");
                return;
            }
            StationTypeEnum type = stationController.getStationType(typeCombo.getValue());
            if (!stationController.hasSufficientBudget()) {
                errorMessage.setText("You don't have sufficient budget!");
                return;
            }
            StationCenterEnum center = null;
            if (type == StationTypeEnum.STATION) {
                if (centerCombo.getValue() == null) {
                    errorMessage.setText("Select a center type!");
                    return;
                }
                center = StationCenterEnum.valueOf(centerCombo.getValue());
            }
            String name = stationController.getStationName(x, y);
            stationController.buildStation(name, x, y, type, center);
            updateUIAfterBuild();
            clearFormFields();
            returnToMainView();
        } catch (NumberFormatException ex) {
            errorMessage.setText("Invalid coordinates!");
        } catch (IllegalStateException ex) {
            controller.showAlert("Error", ex.getMessage());
        } catch (IllegalArgumentException ex) {
            errorMessage.setText("Invalid map or location: " + ex.getMessage());
        }
    }

    /**
     * Returns the UI to the main game view, hiding the build station form and showing other UI elements.
     * Updates the grid display and clears form fields.
     */
    public void returnToMainView() {
        if (buildStationContainer != null) {
            buildStationContainer.setVisible(false);
            buildStationContainer.setManaged(false);
        }
        if (controller != null && controller.getGridViewController() != null) {
            controller.getGridViewController().updateGrid();
        }
        controller.getMapPane().setVisible(true);
        clearFormFields();
    }

    /**
     * clears all form fields and resets labels to their default state.
     */
    private void clearFormFields() {
        xField.clear();
        yField.clear();
        typeCombo.getSelectionModel().clearSelection();
        centerCombo.getSelectionModel().clearSelection();
        errorMessage.setText("");
        nameLabel.setText("Station Name: (Enter valid coordinates)");
        budgetLabel.setText("Budget Check: (Select a station type)");
        budgetLabel.getStyleClass().removeAll("sufficient", "insufficient");
        centerCombo.setDisable(true);
    }

    /**
     * Updates the station name label based on the entered coordinates.
     *
     * @throws NumberFormatException If the coordinate inputs are not valid integers.
     * @throws IllegalStateException If the simulator is not initialized.
     * @throws IllegalArgumentException If the map or coordinates are invalid.
     */
    private void updateStationName() {
        try {
            stationController.getCurrentSimulator();
            int x = Integer.parseInt(xField.getText());
            int y = Integer.parseInt(yField.getText());
            String name = stationController.getStationName(x, y);
            nameLabel.setText("Station Name: " + name);
        } catch (NumberFormatException e) {
            nameLabel.setText("Station Name: (Enter valid coordinates)");
        } catch (IllegalStateException e) {
            nameLabel.setText("Station Name: (Simulator not initialized)");
            errorMessage.setText(e.getMessage());
        } catch (IllegalArgumentException e) {
            nameLabel.setText("Station Name: (Invalid map or coordinates)");
            errorMessage.setText(e.getMessage());
        }
    }

    /**
     * Updates the budget label to indicate whether the budget is sufficient for the selected station type.
     *
     * @param type The selected station type.
     * @throws IllegalStateException If the simulator is not initialized.
     */
    private void updateBudgetCheck(StationTypeEnum type) {
        try {
            stationController.getCurrentSimulator();
            if (stationController.hasSufficientBudget()) {
                budgetLabel.setText("Budget Check: Sufficient (Cost: $" +
                        stationController.getStationType(type.getName()).getCost() + ")");
                budgetLabel.getStyleClass().remove("insufficient");
                budgetLabel.getStyleClass().add("sufficient");
            } else {
                budgetLabel.setText("Budget Check: Insufficient (Cost: $" +
                        stationController.getStationType(type.getName()).getCost() + ")");
                budgetLabel.getStyleClass().remove("sufficient");
                budgetLabel.getStyleClass().add("insufficient");
            }
        } catch (IllegalStateException e) {
            budgetLabel.setText("Budget Check: (Simulator not initialized)");
            budgetLabel.getStyleClass().removeAll("sufficient", "insufficient");
        }
    }

    /**
     * Updates the UI after a station is successfully built, refreshing the budget and year display.
     *
     * @throws IllegalStateException If the simulator is not initialized.
     */
    private void updateUIAfterBuild() {
        try {
            stationController.getCurrentSimulator();
            Label infoLabel = controller.getInfoLabel();
            infoLabel.setText(String.format("Current Year: %d  Current Budget: %.2f$",
                    stationController.getCurrentSimulator().getCurrentYear(),
                    stationController.getCurrentSimulator().getCurrentBudget()));
        } catch (IllegalStateException e) {
            controller.showAlert("Error", e.getMessage());
        }
    }
}