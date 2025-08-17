package pt.ipp.isep.dei.Sprint3.ui.gui.menu;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import pt.ipp.isep.dei.Sprint3.controller.AssignTrainRouteController;
import pt.ipp.isep.dei.Sprint3.domain.*;
import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AssignTrainRouteUI {

    public VBox assignTrainContainer;
    public Button assignRouteButton;
    public Button addStationButton;

    @FXML private ListView<Station> availableStationsListView;

    @FXML private ListView<Cargo> cargoListView;

    @FXML private ListView<String> selectedStationsListView;

    @FXML private Label messageLabel;

    /** Button to cancel the action and return to the main view. */
    @FXML private Button cancelButton;

    /** The main game controller that manages the UI flow. */
    private GameController controller;

    private AssignTrainRouteController trainController;

    private Train selectedTrain;

    /** Label displaying error messages for invalid inputs or actions. */


    private final List<Station> selectedStations = new ArrayList<>();

    public AssignTrainRouteUI(SimulatorController simulatorController, GameController controller) {
        this.controller = controller;
        this.trainController = new AssignTrainRouteController(simulatorController);
    }


    @FXML
    public void initialize() {
//        availableStationsListView = new ListView<>();
    }

    @FXML
    public void onAddStation() {
        Station selectedStation = availableStationsListView.getSelectionModel().getSelectedItem();
        if (selectedStation == null) {
            messageLabel.setText("Please select a station.");
            return;
        }
        selectedStations.add(selectedStation);
        updateSelectedStationsListView();
        //clearSelections();
        messageLabel.setText("");
    }

    @FXML
    public void handleAvailableStationListClicked() {
        Station selectedStation = this.availableStationsListView.getSelectionModel().getSelectedItem();
        if(selectedStation != null) {
            loadCargoForStation(selectedStation);
        } else {
            cargoListView.setItems(FXCollections.observableArrayList());
        }
    }

    @FXML
    public void handleAssignRoute() {
        try {
            boolean validRoute = true;
            for(int i = 0; i < selectedStations.size() - 1; i++) {
                Station firstStation = selectedStations.get(i);
                Station secondStation = selectedStations.get(i + 1);
                if(!this.trainController.checkIfPathExists(firstStation, secondStation, this.selectedTrain.isElectric())) {
                    validRoute = false;
                }
            }
            if(assignTrainContainer != null) {
                assignTrainContainer.setVisible(true);
                assignTrainContainer.setManaged(true);
            }
            if(validRoute) {
                this.trainController.assignTrainRoute(this.selectedTrain, this.selectedStations);
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Route Assignment");
                alert.setHeaderText("Confirmation");
                alert.setContentText("Route assigned successfully.");
                alert.showAndWait();
            } else {
                this.clearAll();
            }

        } catch (IllegalStateException e) {
            controller.showAlert("Error", e.getMessage());
        }
    }

    private void clearFormFields() {
        availableStationsListView.getItems().clear();
        cargoListView.getItems().clear();
        selectedStationsListView.getItems().clear();
        messageLabel.setText("");
    }

    private void clearAll() {
        selectedStations.clear();
        selectedStationsListView.setItems(FXCollections.observableArrayList());
        clearSelections();
        clearFormFields();
    }

    private void clearSelections() {
        availableStationsListView.getSelectionModel().clearSelection();
        cargoListView.setItems(FXCollections.observableArrayList());
        cargoListView.getSelectionModel().clearSelection();
    }

    @FXML
    public void onCancel() {
        Stage stage = (Stage) this.cancelButton.getScene().getWindow();
        stage.close();
    }

    public void loadInitialData(Train selectedTrain) {
        this.selectedTrain = selectedTrain;
        if (trainController == null) return;

        List<Station> stations = trainController.getStations();
        availableStationsListView.setItems(FXCollections.observableArrayList(stations));
        availableStationsListView.refresh();
    }

    private void loadCargoForStation(Station station) {
        List<Cargo> cargoList = trainController.getCargoForStation(station);
        cargoListView.setItems(FXCollections.observableArrayList(cargoList));
    }

    private void updateSelectedStationsListView() {
        List<String> displayList = new ArrayList<>();
        for (int i = 0; i < selectedStations.size(); i++) {
            Station st = selectedStations.get(i);
            List<Cargo> cargos = st.getSupplyCargo().toList();
            String cargosStr = cargos.stream().map(Cargo::toString).collect(Collectors.joining(", "));
            displayList.add(st + " - Cargo: " + cargosStr);
        }
        selectedStationsListView.setItems(FXCollections.observableArrayList(displayList));
    }
}