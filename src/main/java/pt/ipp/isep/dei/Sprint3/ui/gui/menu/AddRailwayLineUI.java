package pt.ipp.isep.dei.Sprint3.ui.gui.menu;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;
import pt.ipp.isep.dei.Sprint3.domain.Station;
import pt.ipp.isep.dei.Sprint3.controller.AddRailwayLineController;
import pt.ipp.isep.dei.Sprint3.domain.constants.LineTypeEnum;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class AddRailwayLineUI implements Initializable {
    private SimulatorController simulatorController;
    private AddRailwayLineController controller;
    private Station firstStation;
    private Station secondStation;
    private LineTypeEnum lineType;
    private boolean isElectric;
    private List<Station> stations;

    @FXML
    private Button btnBack;

    @FXML
    private Button btnConfirm;

    @FXML
    private CheckBox chcElectrified;

    @FXML
    private ComboBox<Station> cmbFirstStation;

    @FXML
    private ComboBox<ListItem<LineTypeEnum>> cmbLineType;

    @FXML
    private ComboBox<Station> cmbSecondStation;

    @FXML
    private HBox hBoxConfirmSection;

    @FXML
    private HBox hBoxLineSection;

    @FXML
    private HBox hBoxSecondStation;

    @FXML
    private Label lblFirstStation;

    @FXML
    private Label lblHeader;

    @FXML
    private Label lblInstructions;

    @FXML
    private Label lblLineType;

    @FXML
    private Label lblSecondStation;

    public AddRailwayLineUI(SimulatorController simulatorController) {
        this.simulatorController = simulatorController;
    }

    public void beforeShow() {
        this.stations = this.controller.getStations();
        this.cmbFirstStation.getItems().addAll(stations);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        this.controller = new AddRailwayLineController(simulatorController);
        this.hBoxSecondStation.setVisible(false);
        this.hBoxLineSection.setVisible(false);
        this.lblInstructions.setText("Note: A railway line can be replaced by a better line, but not by a worse line.\nHierarchy: single_normal < double_normal < single_electric < double_electric");
        addLineComboBoxItems();
    }

    private void addLineComboBoxItems() {
        LineTypeEnum[] lineTypes = this.controller.getLineTypes();
        for(LineTypeEnum lineType : lineTypes) {
            String lineTypeName = this.controller.getLineTypeName(lineType);
            this.cmbLineType.getItems().add(new ListItem<>(lineTypeName, lineType));
        }
    }

    private void clearComboBoxes() {
        this.cmbFirstStation.getSelectionModel().clearSelection();
        this.cmbSecondStation.getSelectionModel().clearSelection();
        this.cmbSecondStation.getItems().clear();
        this.cmbLineType.getSelectionModel().clearSelection();
    }

    private void hideSections() {
        clearComboBoxes();
        this.hBoxSecondStation.setVisible(false);
        this.hBoxLineSection.setVisible(false);
        this.cmbSecondStation.getSelectionModel().clearSelection();
    }


    private void showSecondStationSection() {
        this.hBoxSecondStation.setVisible(true);
        this.cmbSecondStation.getItems().clear();
        this.hBoxLineSection.setVisible(false);
        this.cmbSecondStation.getSelectionModel().clearSelection();
        List<Station> stations = this.controller.getStationsExceptStation(this.cmbFirstStation.getValue());
        this.cmbSecondStation.getItems().addAll(stations);
    }

    private void showLineSection() {
        this.hBoxLineSection.setVisible(true);
        this.cmbLineType.getSelectionModel().clearSelection();
        this.chcElectrified.setSelected(false);
    }

    private void resetStage() {
        this.firstStation = null;
        this.secondStation = null;
        this.lineType = null;
        this.isElectric = false;
        hideSections();
    }

    @FXML
    void handleBackButtonClicked(MouseEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    @FXML
    void handleCheckBoxAction(ActionEvent event) {
        isElectric = chcElectrified.isSelected();
    }

    @FXML
    void handleConfirmButtonClicked(MouseEvent event) {
        if(cmbFirstStation.getSelectionModel().getSelectedItem() != null && cmbSecondStation.getSelectionModel().getSelectedItem() != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Railway Line Creation");
            alert.setHeaderText("Confirmation");
            alert.setContentText("Confirm action?");
            if(alert.showAndWait().get() == ButtonType.OK) {
                this.firstStation = this.cmbFirstStation.getValue();
                this.secondStation = this.cmbSecondStation.getValue();
                this.lineType = this.cmbLineType.getValue().getObject();
                this.isElectric = this.chcElectrified.isSelected();
                if(this.controller.createRailwayLine(firstStation, secondStation, lineType, isElectric)) {
                    Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
                    successAlert.setTitle("Railway Line Creation");
                    successAlert.setHeaderText("Success in execution");
                    successAlert.setContentText("Operation Success");
                    successAlert.showAndWait();
                } else {
                    Alert failureAlert = new Alert(Alert.AlertType.ERROR);
                    failureAlert.setTitle("Railway Line Creation");
                    failureAlert.setHeaderText("Failure in execution");
                    failureAlert.setContentText("Error: Railway Line was not created. Please check the Railway Line hierarchy.");
                    failureAlert.showAndWait();
                }
                this.resetStage();
            } else {
                event.consume();
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Railway Line Creation");
            alert.setHeaderText("Error");
            alert.setContentText("Error: Missing Station(s). Please select both stations.");
            alert.showAndWait();
        }
    }

    @FXML
    void handleFirstComboBoxSelection(ActionEvent event) {
        this.hBoxLineSection.setVisible(false);
        this.hBoxConfirmSection.setVisible(false);
        showSecondStationSection();
    }

    @FXML
    void handleLineComboBoxSelection(ActionEvent event) {
        this.hBoxConfirmSection.setVisible(true);
    }

    @FXML
    void handleSecondComboBoxSelection(ActionEvent event) {
        showLineSection();
        this.hBoxConfirmSection.setVisible(false);
    }
}
