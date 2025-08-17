package pt.ipp.isep.dei.Sprint3.ui.gui.menu;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import pt.ipp.isep.dei.Sprint3.domain.Simulator;
import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class SimulatorUI implements Initializable {
    private SimulatorController controller;

    @FXML
    private Stage logWindow;

    @FXML
    private Button btnPause;

    @FXML
    private Button btnStart;

    @FXML
    private Label lblDate;

    public SimulatorUI(SimulatorController controller) {
        this.controller = controller;
        this.controller.resetLoopProgress();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        this.showCurrentDate(this.controller.getCurrentMonth(), this.controller.getCurrentYear());
    }

    private void showCurrentDate(String month, int year) {
        this.lblDate.setText(String.format("%s, %d", month, year));
    }

    @FXML
    void handlePauseButtonClicked(MouseEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    void handlePauseFromLogWindow(Stage otherStage) {
        Stage thisStage = (Stage) this.btnPause.getScene().getWindow();
        otherStage.close();
        thisStage.close();
    }

    @FXML
    void handleStartButtonClicked() {
        List<Object> yearStatistics = this.controller.startSimulator();
        showCurrentDate(this.controller.getCurrentMonth(), this.controller.getCurrentYear());
        if(yearStatistics != null) {
            try {
                FXMLLoader logLoader = new FXMLLoader(getClass().getResource("/fxml/YearLog.fxml"));
                logLoader.setControllerFactory(param -> new YearLogUI(yearStatistics, this));
                this.logWindow = new Stage();
                Parent logView = logLoader.load();
                Scene logScene = new Scene(logView);
                this.logWindow.setTitle("Simulation");
                this.logWindow.setScene(logScene);
                this.logWindow.show();
                this.handleStartButtonClicked();
            } catch(IOException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Failure in loading stage");
                alert.setContentText("Error: failure in loading javaFX stage");
                alert.showAndWait();
            }
        }
    }
}
