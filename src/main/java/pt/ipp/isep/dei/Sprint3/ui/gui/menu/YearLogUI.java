package pt.ipp.isep.dei.Sprint3.ui.gui.menu;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import pt.ipp.isep.dei.Sprint3.domain.constants.LocomotiveEnum;
import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;

import java.awt.event.ActionEvent;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class YearLogUI implements Initializable {
    private List<Object> yearLog;
    private SimulatorUI simulatorUI;

    @FXML
    private TextArea txtLog;

    @FXML
    private Button btnContinue;

    @FXML
    private Button btnPause;

    public YearLogUI(List<Object> yearLog, SimulatorUI simulatorUI) {
        this.simulatorUI = simulatorUI;
        this.yearLog = yearLog;
        this.showYearLog();
    }

    public boolean validateLog() {
        if(this.yearLog.get(0) instanceof List<?>) {
            List<?> costsList = (List<?>) this.yearLog.get(0);
            for(Object cost : costsList) {
                if(!(cost instanceof Double)) {
                    return false;
                }
            }
        } else {
            return false;
        }
        if(!(this.yearLog.get(1) instanceof Double)) {
            return false;
        }
        if(this.yearLog.get(2) instanceof List<?>) {
            List<?> locomotiveList = (List<?>) this.yearLog.get(0);
            for(Object locomotiveName : locomotiveList) {
                if(!(locomotiveName instanceof String)) {
                    return false;
                }
            }
        } else {
            return false;
        }
        return true;
    }

    public void showFinancesTable() {
        List<?> costs = (List<?>) this.yearLog.get(0);
        this.txtLog.appendText("Year Financial Results:\n");
        this.txtLog.appendText(String.format("- Track Maintenance Cost: %.2f\n", (Double) costs.get(0)));
        this.txtLog.appendText(String.format("- Fuel Cost: %.2f\n", (Double) costs.get(1)));
        this.txtLog.appendText(String.format("- Train Maintenance Cost: %.2f\n\n", (Double) costs.get(2)));
    }

    public void showCargoRevenue() {
        Double cargoRevenue = (Double) this.yearLog.get(1);
        this.txtLog.appendText(String.format("Total Cargo Revenue: %.2f\n\n", cargoRevenue));
    }

    public void showNewLocomotives() {
        List<?> locomotiveNames = (List<?>) this.yearLog.get(2);
        this.txtLog.appendText("New Available Locomotives:\n");
        for(int i = 0; i < locomotiveNames.size(); i++) {
            String locomotiveName = (String) locomotiveNames.get(i);
            this.txtLog.appendText(String.format("- %s\n", locomotiveName));
        }
    }

    public void showYearLog() {
        if(validateLog()) {
            this.showFinancesTable();
            this.showCargoRevenue();
            this.showNewLocomotives();
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        this.txtLog.setEditable(false);
        this.showYearLog();
    }

    @FXML
    void handleContinueButtonClicked() {
        Stage thisStage = (Stage) this.btnContinue.getScene().getWindow();
        thisStage.close();
    }

    @FXML
    void handlePauseButtonClicked() {
        Stage thisStage = (Stage) this.btnContinue.getScene().getWindow();
        this.simulatorUI.handlePauseFromLogWindow(thisStage);
    }
}
