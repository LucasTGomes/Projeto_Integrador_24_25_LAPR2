package pt.ipp.isep.dei.Sprint3.ui.gui.menu;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import pt.ipp.isep.dei.Sprint3.domain.CargoList;
import pt.ipp.isep.dei.Sprint3.domain.Train;
import pt.ipp.isep.dei.Sprint3.domain.TrainList;
import pt.ipp.isep.dei.Sprint3.domain.constants.LocomotiveEnum;
import pt.ipp.isep.dei.Sprint3.controller.ListTrainsController;
import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class ListTrainsUI implements Initializable {
    private GameController gameController;
    private SimulatorController simulatorController;
    private ListTrainsController controller;
    private TrainList sortedTrains;
    private Stage assignTrainRouteStage;
    private AssignTrainRouteUI assignTrainRouteUI;

    @FXML
    private VBox listTrainsView;

    @FXML
    private Button btnBack;

    @FXML
    private Label lblHeader;

    @FXML
    private ListView<ListItem<Train>> trainLists;

    public ListTrainsUI(SimulatorController simulatorController, GameController controller) {
        this.simulatorController = simulatorController;
        this.gameController = controller;
    }

    public void beforeShow(GameController gameController) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/AssignTrainRoute.fxml"));
            loader.setControllerFactory(param -> new AssignTrainRouteUI(simulatorController, gameController));
            Parent root = loader.load();
            this.assignTrainRouteUI = loader.getController();
            Scene scene = new Scene(root);
            assignTrainRouteStage = new Stage();
            assignTrainRouteStage.setTitle("Assign Train to Route");
            assignTrainRouteStage.setScene(scene);
            showTrainLists();
        } catch(IOException e) {
            showAlert("Error", "Failed to initialize Assign Train Route Controller");
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        this.controller = new ListTrainsController(simulatorController);
    }

    private void showTrainLists() {
        this.trainLists.getItems().clear();
        List<TrainList> sortedGroupedTrainLists = this.controller.getSortedGroupedTrainLists();
        for(TrainList trainList : sortedGroupedTrainLists) {
            LocomotiveEnum groupLocomotive = this.controller.getGroupedListLocomotive(trainList);
            this.trainLists.getItems().add(new ListItem<>(String.format("Locomotive  -  %s:", groupLocomotive.getType()), null));
            for(Train train : trainList.toList()) {
                String trainName = this.controller.getTrainName(train);
                CargoList trainCarriages = this.controller.getTrainCarriages(train);
                this.trainLists.getItems().add(new ListItem<>(String.format("-  name: %s | cargo: %s", trainName, trainCarriages.toString()), train));
            }
            this.trainLists.getItems().add(new ListItem<>("", null));
        }
    }

    @FXML
    void handleListItemClicked(MouseEvent event) {
        ListItem<Train> selectedItem = trainLists.getSelectionModel().getSelectedItem();
        if(selectedItem != null && selectedItem.getObject() != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Route Assignment");
            alert.setHeaderText("Confirmation");
            alert.setContentText("Do you wish to assign this train to a route?");
            if(alert.showAndWait().get() == ButtonType.OK) {
                assignTrainRouteUI.loadInitialData(selectedItem.getObject());
                assignTrainRouteStage.show();
            } else {
                event.consume();
            }
            trainLists.getSelectionModel().clearSelection();
        }
    }

    @FXML
    void handleBackButtonClicked(/*MouseEvent event*/) {
        listTrainsView.setVisible(false);
        gameController.getMapPane().setVisible(true);
    }

    public void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
