package pt.ipp.isep.dei.Sprint3.ui.gui.menu;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.*;
import javafx.scene.control.*;
import javafx.stage.Stage;
import pt.ipp.isep.dei.Sprint3.domain.Grid;
import pt.ipp.isep.dei.Sprint3.domain.Simulator;
import pt.ipp.isep.dei.Sprint3.ui.gui.controller.*;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;
import java.util.ResourceBundle;

public class GameController implements Initializable {
    @FXML private StackPane mainContent;
    @FXML private Pane mapPane;
    @FXML private Label infoLabel;
    @FXML private Button buildStationButton;
    @FXML private Stage simulatorSpeedWindow;
    @FXML private Stage simulationWindow;
    @FXML private Button btnSimulatorSpeed;
    @FXML private VBox buildStationView;
    @FXML private Button upgradeStationButton;
    @FXML private VBox upgradeStationView;
    @FXML private Button buyLocomotiveButton;
    @FXML private VBox stationDetailsView;
    @FXML private Button stationDetailsButton;
    @FXML private VBox buyLocomotiveView;
    @FXML private VBox listTrainsView;
    @FXML private Stage buildRailwayLineWindow;
    @FXML private Button assignRouteButton;
    @FXML private Button exitButton;

    private SimulatorController simulatorController;
    private Simulator simulator;
    private BuildStationUI buildStationUI;
    private GridViewController gridViewController;
    private UpgradeStationUI upgradeStationUI;
    private BuyLocomotiveUI buyLocomotiveFXController;
    private ListTrainsUI listTrainsUIController;
    private StationDetailsUI stationDetailsUI;
    private AddRailwayLineUI addRailwayLineUI;

    public GameController(SimulatorController simulatorController) {
        this.simulatorController = simulatorController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            if (simulatorController == null) {
                simulatorController = new SimulatorController();
            }

            // Build Station
            FXMLLoader buildLoader = new FXMLLoader(getClass().getResource("/fxml/BuildStation.fxml"));
            buildLoader.setControllerFactory(param -> new BuildStationUI(simulatorController, this));
            this.buildStationView = buildLoader.load();
            this.buildStationUI = buildLoader.getController();

            // Upgrade Station
            FXMLLoader upgradeLoader = new FXMLLoader(getClass().getResource("/fxml/UpgradeStation.fxml"));
            upgradeLoader.setControllerFactory(param -> new UpgradeStationUI(simulatorController, this));
            this.upgradeStationView = upgradeLoader.load();
            this.upgradeStationUI = upgradeLoader.getController();

            //Station Details
            FXMLLoader statLoader = new FXMLLoader(getClass().getResource("/fxml/StationDetails.fxml"));
            statLoader.setControllerFactory(param -> new StationDetailsUI(simulatorController, this));
            this.stationDetailsView = statLoader.load();
            this.stationDetailsUI = statLoader.getController();

            // Buy Locomotive
            FXMLLoader buyLoader = new FXMLLoader(getClass().getResource("/fxml/BuyLocomotive.fxml"));
            buyLoader.setControllerFactory(param -> new BuyLocomotiveUI(simulatorController, this));
            this.buyLocomotiveView = buyLoader.load();
            this.buyLocomotiveFXController = buyLoader.getController();

            // Change Simulator Speed
            FXMLLoader simulatorSpeedLoader = new FXMLLoader(getClass().getResource("/fxml/SimulatorSpeed.fxml"));
            simulatorSpeedLoader.setControllerFactory(param -> new SimulatorSpeedUI(simulatorController));
            this.simulatorSpeedWindow = new Stage();
            Parent simulatorSpeedView = simulatorSpeedLoader.load();
            Scene simulatorSpeedScene = new Scene(simulatorSpeedView);
            this.simulatorSpeedWindow.setTitle("Simulator Speed");
            this.simulatorSpeedWindow.setScene(simulatorSpeedScene);

            // List Trains
            FXMLLoader listTrainsLoader = new FXMLLoader(Objects.requireNonNull(getClass().getResource("/fxml/ListTrains.fxml")));
            listTrainsLoader.setControllerFactory(param -> new ListTrainsUI(simulatorController, this));
            this.listTrainsView = listTrainsLoader.load();
            this.listTrainsUIController = listTrainsLoader.getController();

            // Build Railway Line
            FXMLLoader buildLineLoader = new FXMLLoader(getClass().getResource("/fxml/AddRailwayLine.fxml"));
            buildLineLoader.setControllerFactory(param -> new AddRailwayLineUI(simulatorController));
            this.buildRailwayLineWindow = new Stage();
            Parent buildLineView = buildLineLoader.load();
            Scene buildLineScene = new Scene(buildLineView);
            this.buildRailwayLineWindow.setTitle("Build Railway Line");
            this.buildRailwayLineWindow.setScene(buildLineScene);
            this.addRailwayLineUI = buildLineLoader.getController();

            // Start Simulation
            FXMLLoader simulationLoader = new FXMLLoader(getClass().getResource("/fxml/Simulation.fxml"));
            simulationLoader.setControllerFactory(param -> new SimulatorUI(simulatorController));
            this.simulationWindow = new Stage();
            Parent simulationView = simulationLoader.load();
            Scene simulationScene = new Scene(simulationView);
            this.simulationWindow.setTitle("Simulation");
            this.simulationWindow.setScene(simulationScene);

            mainContent.getChildren().addAll(buildStationView, upgradeStationView, buyLocomotiveView, listTrainsView);
            buildStationView.setVisible(false);
            upgradeStationView.setVisible(false);
            buyLocomotiveView.setVisible(false);
            listTrainsView.setVisible(false);
            stationDetailsView.setVisible(false);

            gridViewController = new GridViewController(mapPane);
            if (buildStationButton != null) {
                buildStationButton.toFront();
            }
            if (upgradeStationButton != null) {
                upgradeStationButton.toFront();
            }
            if (buyLocomotiveButton != null) {
                buyLocomotiveButton.toFront();
            }
            if (stationDetailsButton != null) {
                stationDetailsButton.toFront();
            }
            if (assignRouteButton != null) {
                assignRouteButton.toFront();
            }
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error", "Failed to initialize game controller: " + e.getMessage());
        }
    }

    @FXML
    private void handleBuildStation() {
        if (buildStationUI != null) {
            mapPane.setVisible(false);
            buildStationView.setVisible(true);
            upgradeStationView.setVisible(false);
            buyLocomotiveView.setVisible(false);
            listTrainsView.setVisible(false);
            buildStationUI.handleBuildStation();
        } else {
            showAlert("Error", "Build station controller not initialized");
        }
    }

    @FXML
    private void handleUpgradeStation() {
        if (upgradeStationUI != null) {
            mapPane.setVisible(false);
            upgradeStationView.setVisible(true);
            buildStationView.setVisible(false);
            buyLocomotiveView.setVisible(false);
            listTrainsView.setVisible(false);
            upgradeStationUI.handleUpgradeStation();
        } else {
            showAlert("Error", "Upgrade station controller not initialized");
        }
    }

    @FXML
    private void handleSeeStations() {
        if (stationDetailsUI != null) {
            buildStationView.setVisible(false);
            upgradeStationView.setVisible(false);
            buyLocomotiveView.setVisible(false);
            listTrainsView.setVisible(false);
            stationDetailsView.setVisible(true);
            mapPane.setVisible(false);
            stationDetailsView.setVisible(true);
            stationDetailsUI.handleSeeStations();
        } else {
            showAlert("Error", "Station details controller not initialized");
        }
    }

    @FXML
    private void handleRailwayLine() {
        this.addRailwayLineUI.beforeShow();
        this.buildRailwayLineWindow.show();
    }

    @FXML
    private void handleBuyLocomotive() {
        if (buyLocomotiveFXController != null) {
            buildStationView.setVisible(false);
            upgradeStationView.setVisible(false);
            buyLocomotiveView.setVisible(true);
            stationDetailsView.setVisible(false);
            listTrainsView.setVisible(false);
            mapPane.setVisible(false);
            buyLocomotiveFXController.handleBuyLocomotive();
        } else {
            showAlert("Error", "Buy locomotive controller not initialized");
        }
    }

    @FXML
    private void handleSimulatorSpeed() {
        this.simulatorSpeedWindow.show();
    }

    @FXML
    private void handleSeeTrains() {
        if (simulator != null) {
            this.listTrainsUIController.beforeShow(this);
            buildStationView.setVisible(false);
            upgradeStationView.setVisible(false);
            buyLocomotiveView.setVisible(false);
            listTrainsView.setVisible(true);
            mapPane.setVisible(false);
        } else {
            showAlert("Error", "No simulator initialized for managing trains");
        }
    }

    @FXML
    private void handleRunSimulation() {
        this.simulationWindow.show();
    }

    @FXML
    private void handleExit(ActionEvent event) {
        System.exit(0);
    }

    public Pane getMapPane() {
        return mapPane;
    }

    public Label getInfoLabel() {
        return infoLabel;
    }

    public VBox getBuildStationContainer() {
        if (buildStationView != null) {
            buildStationView.setVisible(true);
            return (VBox) buildStationView.lookup("#buildStationContainer");
        }
        return null;
    }

    public VBox getUpgradeStationContainer() {
        if (upgradeStationView != null) {
            upgradeStationView.setVisible(true);
            return (VBox) upgradeStationView.lookup("#upgradeStationContainer");
        }
        return null;
    }

    public VBox getBuyLocomotiveContainer() {
        if (buyLocomotiveView != null) {
            buyLocomotiveView.setVisible(true);
            return (VBox) buyLocomotiveView.lookup("#buyLocomotiveContainer");
        }
        return null;
    }

    public Simulator getSimulator() {
        return simulator;
    }

    public VBox getStationDetailsContainer() {
        if (stationDetailsView != null) {
            stationDetailsView.setVisible(true);
            return (VBox) stationDetailsView.lookup("#stationDetailsContainer");
        }
        return null;
    }

    public GridViewController getGridViewController() {
        return gridViewController;
    }

    public void setSimulator(Simulator simulator) {
        this.simulator = simulator;
        if (simulator != null) {
            try {
                if (infoLabel != null) {
                    infoLabel.setText(String.format("Current Year: %d  Current Budget: %.2f$",
                            simulator.getCurrentYear(), simulator.getCurrentBudget()));
                } else {
                    throw new IllegalStateException("infoLabel not properly injected from FXML");
                }
                if (buildStationButton != null) {
                    buildStationButton.setDisable(false);
                }
                if (upgradeStationButton != null) {
                    upgradeStationButton.setDisable(false);
                }
                if (buyLocomotiveButton != null) {
                    buyLocomotiveButton.setDisable(false);
                }
                if (stationDetailsButton != null) {
                    stationDetailsButton.setDisable(false);
                }
                if (assignRouteButton != null) {
                    assignRouteButton.setDisable(false);
                }
                Grid mapGrid = simulator.getGrid();
                if (mapGrid == null) {
                    throw new IllegalArgumentException("Map grid is null");
                }
                int gridSizeX = mapGrid.getSizeX();
                int gridSizeY = mapGrid.getSizeY();
                if (gridSizeX > 0 && gridSizeY > 0) {
                    gridViewController.setSimulator(simulator);
                } else {
                    throw new IllegalArgumentException("Invalid grid dimensions: " + gridSizeX + "x" + gridSizeY);
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                showAlert("Error", e.getMessage());
                        e.printStackTrace();
                this.simulator = null;
                if (buildStationButton != null) {
                    buildStationButton.setDisable(true);
                }
                if (upgradeStationButton != null) {
                    upgradeStationButton.setDisable(true);
                }
                if (buyLocomotiveButton != null) {
                    buyLocomotiveButton.setDisable(true);
                }
                if (stationDetailsButton != null) {
                    stationDetailsButton.setDisable(true);
                }
                if (assignRouteButton != null) {
                    assignRouteButton.setDisable(false);
                }
                gridViewController.setSimulator(null);
            }
        } else {
            gridViewController.setSimulator(null);
            if (infoLabel != null) {
                infoLabel.setText("Current Year: " + "N/A" + "Current Budget: " + "N/A");
            }
        }

    }

    public void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}