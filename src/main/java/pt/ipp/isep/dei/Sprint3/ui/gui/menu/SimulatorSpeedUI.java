package pt.ipp.isep.dei.Sprint3.ui.gui.menu;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;
import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorSpeedController;

import java.net.URL;
import java.util.ResourceBundle;

public class SimulatorSpeedUI implements Initializable {
    private SimulatorSpeedController controller;
    private SimulatorController simulatorController;
    private int simulatorSpeed;

    @FXML
    private Button btnBack;

    @FXML
    private Button btnDecrease;

    @FXML
    private Button btnDone;

    @FXML
    private Button btnIncrease;

    @FXML
    private Label lblCurrentSpeed;

    public SimulatorSpeedUI(SimulatorController simulatorController) {
        this.simulatorController = simulatorController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        this.controller = new SimulatorSpeedController(this.simulatorController);
        this.simulatorSpeed = this.controller.getSimulatorSpeed();
        showCurrentSpeed();
    }

    private void showCurrentSpeed() {
        int relativeSpeed = (this.simulatorSpeed >= 12) ? this.simulatorSpeed / 12 : this.simulatorSpeed;
        String unit = (this.simulatorSpeed >= 12) ? "years" : "months";
        this.lblCurrentSpeed.setText(String.format("Current Speed: %d %s", relativeSpeed, unit));
    }

    @FXML
    void handleBackButtonClicked(MouseEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    @FXML
    void handleDecreaseButtonClicked(MouseEvent event) {
        this.simulatorSpeed = this.controller.decreaseSpeed(this.simulatorSpeed);
        showCurrentSpeed();
    }

    @FXML
    void handleDoneButtonClicked(MouseEvent event) {
        this.controller.setSimulatorSpeed(this.simulatorSpeed);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    @FXML
    void handleIncreaseButtonClicked(MouseEvent event) {
        this.simulatorSpeed = this.controller.increaseSpeed(this.simulatorSpeed);
        showCurrentSpeed();
    }
}
