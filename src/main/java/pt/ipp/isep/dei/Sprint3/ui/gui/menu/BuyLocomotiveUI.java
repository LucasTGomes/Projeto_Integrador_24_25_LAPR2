package pt.ipp.isep.dei.Sprint3.ui.gui.menu;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import pt.ipp.isep.dei.Sprint3.controller.BuyLocomotiveController;
import pt.ipp.isep.dei.Sprint3.domain.Simulator;
import pt.ipp.isep.dei.Sprint3.domain.constants.LocomotiveEnum;
import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;

/**
 * Manages the user interface for purchasing locomotives, including selecting locomotive types,
 * specifying train names, and validating budget constraints.
 *
 */
public class BuyLocomotiveUI {

    /** The main game controller that manages the UI flow. */
    private final GameController gameController;

    /** The controller responsible for locomotive purchase logic. */
    private final BuyLocomotiveController buyLocomotiveController;

    /** The current simulator instance. */
    private Simulator simulator;

    /** The container for the buy locomotive form. */
    @FXML private VBox buyLocomotiveContainer;

    /** ComboBox for selecting the locomotive type. */
    @FXML private ComboBox<String> locomotiveComboBox;

    /** TextArea displaying details of the selected locomotive. */
    @FXML private TextArea locomotiveDetailsArea;

    /** TextField for entering the train name. */
    @FXML private TextField trainNameField;

    /** Label displaying the current budget status. */
    @FXML private Label budgetStatusLabel;

    /** Label displaying error messages for invalid inputs or actions. */
    @FXML private Label errorMessageLabel;

    /** Button to confirm the locomotive purchase. */
    @FXML private Button confirmBuyButton;

    /** Button to cancel the purchase and return to the main view. */
    @FXML private Button cancelButton;

    /**
     * Constructs a BuyLocomotiveUI.
     *
     * @param simulatorController The controller managing the simulator instance.
     * @param controller The main game controller for UI navigation.
     */
    public BuyLocomotiveUI(SimulatorController simulatorController, GameController controller) {
        this.gameController = controller;
        this.buyLocomotiveController = new BuyLocomotiveController(simulatorController);
    }

    /**
     * Initializes the Buy Locomotive UI, setting up the form and event handlers.
     * The buy locomotive container is initially hidden.
     */
    @FXML
    public void initialize() {
        if (buyLocomotiveContainer != null) {
            buyLocomotiveContainer.setVisible(false);
            buyLocomotiveContainer.setManaged(false);
        }
        setupEventHandlers();
    }

    /**
     * Populates the locomotive ComboBox with available locomotive types.
     */
    private void populateLocomotiveOptions() {
        if (locomotiveComboBox != null) {
            locomotiveComboBox.getItems().clear();
            if (simulator != null) {
                for (LocomotiveEnum loco : buyLocomotiveController.getAvailableLocomotives()) {
                    locomotiveComboBox.getItems().add(loco.getType());
                }
            }
        }
    }

    /**
     * Sets up event listeners for the ComboBox and buttons to handle user interactions.
     * Updates locomotive details dynamically based on selection.
     */
    private void setupEventHandlers() {
        if (locomotiveComboBox != null) {
            locomotiveComboBox.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> updateLocomotiveDetails());
        }
        if (confirmBuyButton != null) {
            confirmBuyButton.setOnAction(e -> handlePurchaseOption());
        }
        if (cancelButton != null) {
            cancelButton.setOnAction(e -> returnToMainView());
        }
    }

    /**
     * Updates the locomotive details TextArea based on the selected locomotive type.
     */
    private void updateLocomotiveDetails() {
        if (locomotiveDetailsArea == null) {
            return;
        }
        String selectedLocomotive = locomotiveComboBox != null ? locomotiveComboBox.getValue() : null;
        if (selectedLocomotive != null && simulator != null) {
            LocomotiveEnum loco = buyLocomotiveController.getCurrentSimulator().getLocomotiveByName(selectedLocomotive);
            if (loco != null) {
                locomotiveDetailsArea.setText(String.format(
                        "Type: %s\nCost: %.2f$\nSpeed: %d km/h\nMaintenance Cost: %.2f$",
                        loco.getType(), loco.getPrice(), loco.getTopSpeed(), loco.getMaintenanceCost()));
                return;
            }
        }
        locomotiveDetailsArea.setText("Select a locomotive to view details.");
    }

    /**
     * Displays the buy locomotive form and prepares it for user input.
     * Hides the map pane and shows the locomotive purchase container.
     *
     * @throws IllegalStateException If the simulator is not initialized.
     */
    public void handleBuyLocomotive() {
        try {
            this.simulator = buyLocomotiveController.getCurrentSimulator();
            if (simulator == null) {
                throw new IllegalStateException("Simulator is not initialized.");
            }
            if (gameController.getMapPane() != null) {
                gameController.getMapPane().setVisible(false);
            }
            VBox buyContainer = gameController.getBuyLocomotiveContainer();
            if (buyContainer != null) {
                buyContainer.setVisible(true);
                buyContainer.setManaged(true);
            }
            if (buyLocomotiveContainer != null) {
                buyLocomotiveContainer.setVisible(true);
                buyLocomotiveContainer.setManaged(true);
            }
            if (errorMessageLabel != null) {
                errorMessageLabel.setText("");
            }
            if (budgetStatusLabel != null) {
                budgetStatusLabel.setText(String.format("Budget: %.2f€", simulator.getCurrentBudget()));
            }
            populateLocomotiveOptions();
            updateLocomotiveDetails();
        } catch (IllegalStateException e) {
            gameController.showAlert("Error", e.getMessage());
            returnToMainView();
        }
    }

    /**
     * Handles the locomotive purchase action by validating the selected locomotive and train name.
     */
    private void handlePurchaseOption() {
        String locomotiveName = locomotiveComboBox != null ? locomotiveComboBox.getValue() : null;
        if (locomotiveName == null || locomotiveName.isEmpty()) {
            errorMessageLabel.setText("Please select a locomotive.");
            return;
        }

        LocomotiveEnum locomotive = buyLocomotiveController.getCurrentSimulator().getLocomotiveByName(locomotiveName);
        if (locomotive == null) {
            errorMessageLabel.setText("Invalid locomotive selected.");
            return;
        }

        handleRequestTrainName(locomotive);
    }

    /**
     * Validates the train name and proceeds with the purchase if valid.
     *
     * @param locomotive The selected locomotive type.
     */
    private void handleRequestTrainName(LocomotiveEnum locomotive) {
        String trainName = trainNameField != null ? trainNameField.getText() : null;
        if (trainName == null || trainName.isBlank() || !validateTrainName(trainName)) {
            errorMessageLabel.setText("Please enter a valid train name (letters, digits, or spaces only).");
            return;
        }

        handleConfirmBuy(locomotive.getType(), trainName);
    }

    /**
     * Validates the train name to ensure it contains only letters, digits, or spaces.
     *
     * @param trainName The train name to validate.
     * @return true if the train name is valid, false otherwise.
     */
    private boolean validateTrainName(String trainName) {
        if (trainName != null && !trainName.isBlank()) {
            char[] fileChars = trainName.toCharArray();
            for (char c : fileChars) {
                if (!Character.isLetterOrDigit(c) && !(c == ' ')) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    /**
     * Confirms the locomotive purchase, updates the simulator, and refreshes the UI.
     *
     * @param locomotiveName The name of the locomotive type to purchase.
     * @param trainName The name assigned to the train.
     * @throws IllegalStateException If the simulator is not initialized or the purchase fails.
     */
    private void handleConfirmBuy(String locomotiveName, String trainName) {
        try {
            boolean success = buyLocomotiveController.buyLocomotive(locomotiveName, trainName);
            if (success) {
                errorMessageLabel.setText("Locomotive purchased successfully!");
                updateUIAfterSale();
                returnToMainView();
            } else {
                errorMessageLabel.setText("Purchase failed. Insufficient budget or invalid train name.");
            }
        } catch (IllegalStateException e) {
            errorMessageLabel.setText("Error: " + e.getMessage());
        }
    }

    /**
     * Returns the UI to the main game view, hiding the buy locomotive form and showing the map pane.
     */
    public void returnToMainView() {
        if (buyLocomotiveContainer != null) {
            buyLocomotiveContainer.setVisible(false);
            buyLocomotiveContainer.setManaged(false);
        }
        gameController.getMapPane().setVisible(true);
        clearForm();
    }

    /**
     * Clears all form fields and resets labels and TextArea to their default state.
     */
    private void clearForm() {
        if (locomotiveComboBox != null) {
            locomotiveComboBox.getSelectionModel().clearSelection();
        }
        if (trainNameField != null) {
            trainNameField.clear();
        }
        if (errorMessageLabel != null) {
            errorMessageLabel.setText("");
        }
        if (locomotiveDetailsArea != null) {
            locomotiveDetailsArea.setText("Select a locomotive to view details.");
        }
    }

    /**
     * Updates the UI after a locomotive is successfully bought, refreshing the budget and year display.
     *
     * @throws IllegalStateException If the simulator is not initialized.
     */
    private void updateUIAfterSale() {
        try {
            buyLocomotiveController.getCurrentSimulator();
            Label infoLabel = gameController.getInfoLabel();
            infoLabel.setText(String.format("Current Year: %d  Current Budget: %.2f$",
                    buyLocomotiveController.getCurrentSimulator().getCurrentYear(),
                    buyLocomotiveController.getCurrentSimulator().getCurrentBudget()));
        } catch (IllegalStateException e) {
            gameController.showAlert("Error", e.getMessage());
        }
    }
}