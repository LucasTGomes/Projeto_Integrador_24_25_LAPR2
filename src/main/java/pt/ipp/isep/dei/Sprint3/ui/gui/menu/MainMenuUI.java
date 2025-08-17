package pt.ipp.isep.dei.Sprint3.ui.gui.menu;

import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.util.Pair;
import pt.ipp.isep.dei.Sprint3.controller.AuthenticationController;
import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;
import pt.isep.lei.esoft.auth.mappers.dto.UserRoleDTO;
import pt.ipp.isep.dei.Sprint3.domain.Map;
import pt.ipp.isep.dei.Sprint3.domain.Scenario;
import pt.ipp.isep.dei.Sprint3.domain.Simulator;

import java.io.*;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.ResourceBundle;

public class MainMenuUI implements Initializable {

    @FXML
    private VBox devTeamPanel;
    @FXML
    private ImageView devImage;
    @FXML
    private Label devName;
    @FXML
    private Button nextDevButton;
    @FXML
    private VBox loginPanel;
    @FXML
    private TextField emailField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Label loginMessage;
    @FXML
    private TextField passwordVisibleField;
    @FXML
    private Button togglePasswordButton;
    @FXML
    private ImageView logoImage;
    @FXML
    private Button btnLogin;
    @FXML
    private Button btnDevTeam;
    @FXML
    private Button btnExit;
    @FXML
    private VBox playerPanel;
    @FXML
    private VBox editorPanel;
    @FXML
    private VBox mapSelectionPanel;
    @FXML
    private FlowPane mapContainer;
    @FXML
    private Label mapSelectionMessage;
    @FXML
    private VBox scenarioSelectionPanel;
    @FXML
    private FlowPane scenarioContainer;
    @FXML
    private Label scenarioSelectionMessage;
    @FXML
    private Label scenarioCreationMessage;
    @FXML
    private VBox simulatorSelectionPanel;
    @FXML
    private FlowPane simulatorContainer;

    private Map selectedMap;
    private Scenario selectedScenario;
    private Simulator selectedSimulator;

    private int remainingAttempts = 3;
    private boolean passwordVisible = false;

    private SimulatorController simulatorController;
    private final AuthenticationController authController = new AuthenticationController();

    private List<Pair<String, String>> developers;
    private int currentDevIndex = 0;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        this.developers = List.of(
                new Pair<>("Sofia Carvalho\n     1240898", "@/images/developers/dev1.png"),
                new Pair<>("Lucas Gomes\n    1240959", "@/images/developers/dev2.jpg"),
                new Pair<>("Diogo Azevedo\n      1240895", "@/images/developers/dev3.jpeg"),
                new Pair<>("Mariana Moreira\n      1240905", "@/images/developers/dev4.jpeg"));
        Circle clip = new Circle(150, 150, 150);
        devImage.setClip(clip);
        nextDevButton.setOnAction(e -> {
            currentDevIndex = (currentDevIndex + 1) % developers.size();
            showCurrentDeveloper();
        });
        this.simulatorController = new SimulatorController();
    }

    @FXML
    private void handleDevTeam() {
        if (!devTeamPanel.isVisible()) {
            loginPanel.setVisible(false);
            devTeamPanel.setVisible(true);
            showCurrentDeveloper();
        } else {
            devTeamPanel.setVisible(false);
        }
    }

    private void showCurrentDeveloper() {
        Pair<String, String> dev = developers.get(currentDevIndex);
        try {
            String imagePath = dev.getValue().substring(1);
            InputStream stream = getClass().getResourceAsStream(imagePath);
            if (stream != null) {
                devImage.setImage(new Image(stream));
            } else {
                System.err.println("Image not found: " + imagePath);
            }
        } catch (Exception e) {
            System.err.println("Error loading image: " + e.getMessage());
        }
        devName.setText(dev.getKey());
    }

    @FXML
    private void handleLogin() {
        if (!loginPanel.isVisible()) {
            devTeamPanel.setVisible(false);
            loginPanel.setVisible(true);
            emailField.clear();
            passwordField.clear();
            emailField.requestFocus();
        } else {
            loginPanel.setVisible(false);
        }
        loginMessage.setText("");
        remainingAttempts = 3;
    }

    @FXML
    private void handleLoginSubmit() {
        String email = emailField.getText();
        String password = passwordVisible ? passwordVisibleField.getText() : passwordField.getText();
        if (authController.doLogin(email, password)) {
            loginMessage.setText("");
            handleSuccessfulLogin();
        } else {
            remainingAttempts--;
            loginMessage.setText(String.format("The email or password are wrong! You have %d attempts left.", remainingAttempts));
            if (remainingAttempts <= 0) {
                emailField.setDisable(true);
                passwordField.setDisable(true);
                passwordVisibleField.setDisable(true);
                togglePasswordButton.setDisable(true);
            }
        }
    }

    @FXML
    private void handleSuccessfulLogin() {
        List<UserRoleDTO> roles = authController.getUserRoles();
        if (roles == null || roles.isEmpty()) {
            showAlert("No Roles", "User has no assigned roles", Alert.AlertType.WARNING);
            return;
        }
        UserRoleDTO role = roles.get(0);
        loginPanel.setVisible(false);
        switch (role.getDescription()) {
            case AuthenticationController.ROLE_EDITOR:
                editorPanel.setVisible(true);
                break;
            case AuthenticationController.ROLE_PLAYER:
                playerPanel.setVisible(true);
                break;
            default:
                showAlert("Unknown Role", "No UI for role: " + role.getDescription(), Alert.AlertType.WARNING);
        }
    }

    @FXML
    void handleBackToLogin() {
        playerPanel.setVisible(false);
        editorPanel.setVisible(false);
        loginPanel.setVisible(true);
        emailField.clear();
        passwordField.clear();
        passwordVisibleField.clear();
        emailField.setDisable(false);
        passwordField.setDisable(false);
        passwordVisibleField.setDisable(false);
        togglePasswordButton.setDisable(false);
        loginMessage.setText("");
        remainingAttempts = 3;
    }

    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void togglePasswordVisibility() {
        passwordVisible = !passwordVisible;
        if (passwordVisible) {
            passwordVisibleField.setText(passwordField.getText());
            passwordVisibleField.setVisible(true);
            passwordField.setVisible(false);
            togglePasswordButton.setText("🙈");
        } else {
            passwordField.setText(passwordVisibleField.getText());
            passwordField.setVisible(true);
            passwordVisibleField.setVisible(false);
            togglePasswordButton.setText("👁");
        }
    }

    @FXML
    public void handleStartGame() {
        setMainMenuVisibility(false);
        mapSelectionPanel.setVisible(true);
        loadAvailableMaps();
        mapSelectionMessage.setText("");
        scenarioSelectionMessage.setText("");
        scenarioCreationMessage.setText("");
    }

    private void setMainMenuVisibility(boolean visible) {
        Platform.runLater(() -> {
            if (visible) {
                logoImage.getStyleClass().remove("hidden");
                btnLogin.getStyleClass().remove("hidden");
                btnDevTeam.getStyleClass().remove("hidden");
                btnExit.getStyleClass().remove("hidden");
                logoImage.setVisible(true);
                btnLogin.setVisible(true);
                btnDevTeam.setVisible(true);
                btnExit.setVisible(true);
            } else {
                logoImage.getStyleClass().add("hidden");
                btnLogin.getStyleClass().add("hidden");
                btnDevTeam.getStyleClass().add("hidden");
                btnExit.getStyleClass().add("hidden");
                PauseTransition pause = new PauseTransition(Duration.millis(0));
                pause.setOnFinished(e -> {
                    logoImage.setVisible(false);
                    btnLogin.setVisible(false);
                    btnDevTeam.setVisible(false);
                    btnExit.setVisible(false);
                    playerPanel.setVisible(false);
                });
                pause.play();
            }
        });
    }

    @FXML
    public void handleStartWithSelectedMap() {
        if (selectedMap != null) {
            mapSelectionPanel.setVisible(false);
            scenarioSelectionPanel.setVisible(true);
            loadAvailableScenarios();
        } else {
            mapSelectionMessage.setText("No Map selected! Please select a Map first!");
        }
    }

    @FXML
    public void handleStartWithSelectedScenario() {
        if (selectedScenario != null) {
            scenarioSelectionPanel.setVisible(false);
            simulatorSelectionPanel.setVisible(true);
            loadAvailableSimulators();
        } else {
            scenarioSelectionMessage.setText("No Scenario selected! Please select a Scenario first!");
        }
    }

    @FXML
    public void handleCreateNewSimulator() {
        if (selectedMap != null && selectedScenario != null) {
            selectedSimulator = selectedScenario.createSimulator(selectedMap, selectedScenario);
            if (selectedSimulator != null) {
                // Calculate the number of existing simulators
                int simulatorCount = 0;
                File simulatorsDir = new File("simulators/" + selectedMap.getName() + "/" + selectedScenario.getName());
                if (simulatorsDir.exists()) {
                    File[] simulatorFiles = simulatorsDir.listFiles((dir, name) -> name.endsWith(".ser"));
                    if (simulatorFiles != null) {
                        simulatorCount = simulatorFiles.length; // Count existing .ser files
                    }
                }
                // Increment to get the ID for the new simulator
                simulatorCount++; // Start at 1 for the first simulator, increment for each new one
                String simulatorId = selectedScenario.getName() + "_Simulation" + simulatorCount;

                selectedSimulator.setSimulatorId(simulatorId);
                selectedSimulator.setMapName(selectedMap.getName());
                selectedSimulator.setScenarioName(selectedScenario.getName());

                simulatorController.startSimulator(selectedSimulator);
                simulatorController.keepSelectedScenario(selectedScenario);

                selectedSimulator.saveSimulator();

                selectedScenario.addSimulator(selectedSimulator);
                // start the game
                startGame();
            } else {
                showAlert("Error", "Failed to create new simulator", Alert.AlertType.ERROR);
            }
        } else {
            showAlert("Error", "Map or scenario not selected", Alert.AlertType.WARNING);
        }
    }

    @FXML
    public void handleStartWithSelectedSimulator() {
        if (selectedSimulator != null) {
            simulatorController.startSimulator(selectedSimulator);
            simulatorController.keepSelectedScenario(selectedScenario);
            startGame();
        } else {
            showAlert("No Simulator Selected", "Please select a simulator first", Alert.AlertType.WARNING);
        }
    }

    @FXML
    public void handleBackToMainMenu() {
        mapContainer.getChildren().forEach(node -> {
            node.getStyleClass().remove("selected");
            node.setStyle("");
        });
        selectedMap = null;
        setMainMenuVisibility(true);
        mapSelectionPanel.setVisible(false);
        playerPanel.setVisible(true);
        mapSelectionMessage.setText("");
    }

    @FXML
    public void handleBackToMapSelection() {
        scenarioContainer.getChildren().forEach(node -> {
            node.getStyleClass().remove("selected");
            node.setStyle("");
        });
        selectedScenario = null;
        scenarioSelectionPanel.setVisible(false);
        mapSelectionPanel.setVisible(true);
    }

    @FXML
    public void handleBackToScenarioSelection() {
        simulatorContainer.getChildren().forEach(node -> {
            node.getStyleClass().remove("selected");
            node.setStyle("");
        });
        selectedSimulator = null;
        simulatorSelectionPanel.setVisible(false);
        scenarioSelectionPanel.setVisible(true);
    }

    @FXML
    private void handleExit(ActionEvent event) {
        System.exit(0);
    }

    private void loadAvailableMaps() {
        mapContainer.getChildren().clear();
        File mapsDir = new File("maps");
        if (!mapsDir.exists()) {
            mapsDir.mkdir();
        }
        File[] mapFiles = mapsDir.listFiles((dir, name) -> name.endsWith(".ser"));
        if (mapFiles != null) {
            for (File mapFile : mapFiles) {
                String mapName = mapFile.getName().replace(".ser", "");
                try {
                    Map map = Map.loadMap(mapName);
                    if (map != null) {
                        createMapTile(map);
                    }
                } catch (Exception e) {
                    System.err.println("Error loading map: " + mapName);
                    e.printStackTrace();
                }
            }
        }
    }

    private void createMapTile(Map map) {
        VBox tile = new VBox(10);
        tile.getStyleClass().add("map-tile");
        tile.setUserData(map);
        ImageView mapIcon = new ImageView();
        try {
            Image iconImage = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/images/map-tile.png")));
            mapIcon.setImage(iconImage);
            mapIcon.setFitWidth(80);
            mapIcon.setFitHeight(80);
            mapIcon.getStyleClass().add("map-tile-image");
            mapIcon.setPreserveRatio(true);
        } catch (Exception e) {
            Label iconPlaceholder = new Label("🗺️");
            iconPlaceholder.setStyle("-fx-font-size: 24pt;");
            tile.getChildren().add(iconPlaceholder);
        }
        Label nameLabel = new Label(map.getName());
        nameLabel.getStyleClass().add("map-tile-title");
        Label detailsLabel = new Label(String.format("%dx%d cells\n%d km/cell",
                map.getSizeX(), map.getSizeY(), map.getScale()));
        detailsLabel.getStyleClass().add("map-tile-details");
        if (mapIcon.getImage() != null) {
            tile.getChildren().add(mapIcon);
        }
        tile.getChildren().addAll(nameLabel, detailsLabel);
        tile.setAlignment(Pos.CENTER);
        tile.setOnMouseEntered(e -> {
            if (!tile.getStyleClass().contains("selected")) {
                tile.setStyle("-fx-background-color: rgba(70, 70, 70, 0.8);");
            }
        });
        tile.setOnMouseExited(e -> {
            if (!tile.getStyleClass().contains("selected")) {
                tile.setStyle("");
            }
        });
        tile.setOnMouseClicked(e -> selectMapTile(tile, map));
        mapContainer.getChildren().add(tile);
    }

    private void selectMapTile(VBox tile, Map map) {
        mapContainer.getChildren().forEach(node -> {
            node.getStyleClass().remove("selected");
            node.setStyle("");
        });
        tile.getStyleClass().add("selected");
        selectedMap = map;
        mapSelectionMessage.setText("");
    }

    private void loadAvailableScenarios() {
        scenarioContainer.getChildren().clear();
        File scenariosDir = new File("scenarios/" + selectedMap.getName());
        if (!scenariosDir.exists()) {
            scenarioCreationMessage.setText("No scenarios found!");
            return;
        }
        File[] scenarioFiles = scenariosDir.listFiles((dir, name) -> name.endsWith(".ser"));
        if (scenarioFiles != null) {
            for (File scenarioFile : scenarioFiles) {
                String scenarioName = scenarioFile.getName().replace(".ser", "");
                try {
                    Scenario scenario = Scenario.loadScenario(selectedMap.getName(), scenarioName);
                    if (scenario != null) {
                        createScenarioTile(scenario);
                    }
                } catch (Exception e) {
                    System.err.println("Error loading scenario: " + scenarioName);
                    e.printStackTrace();
                }
            }
        }
    }

    private void createScenarioTile(Scenario scenario) {
        VBox tile = new VBox(10);
        tile.getStyleClass().add("scenario-tile");
        tile.setUserData(scenario);
        ImageView scenarioIcon = new ImageView();
        try {
            Image iconImage = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/images/scenario-tile.png")));
            scenarioIcon.setImage(iconImage);
            scenarioIcon.setFitWidth(80);
            scenarioIcon.setFitHeight(80);
            scenarioIcon.getStyleClass().add("scenario-tile-image");
            scenarioIcon.setPreserveRatio(true);
        } catch (Exception e) {
            Label iconPlaceholder = new Label("📜");
            iconPlaceholder.setStyle("-fx-font-size: 24pt;");
            tile.getChildren().add(iconPlaceholder);
        }
        Label nameLabel = new Label(scenario.getName());
        nameLabel.getStyleClass().add("scenario-tile-title");
        Label descLabel = new Label(scenario.getDescription() != null ? scenario.getDescription() : "No description");
        descLabel.getStyleClass().add("scenario-tile-details");
        if (scenarioIcon.getImage() != null) {
            tile.getChildren().add(scenarioIcon);
        }
        tile.getChildren().addAll(nameLabel, descLabel);
        tile.setAlignment(Pos.CENTER);
        tile.setOnMouseEntered(e -> {
            if (!tile.getStyleClass().contains("selected")) {
                tile.setStyle("-fx-background-color: rgba(70, 70, 70, 0.8);");
            }
        });
        tile.setOnMouseExited(e -> {
            if (!tile.getStyleClass().contains("selected")) {
                tile.setStyle("");
            }
        });
        tile.setOnMouseClicked(e -> selectScenarioTile(tile, scenario));
        scenarioContainer.getChildren().add(tile);
    }

    private void selectScenarioTile(VBox tile, Scenario scenario) {
        scenarioContainer.getChildren().forEach(node -> {
            node.getStyleClass().remove("selected");
            node.setStyle("");
        });
        tile.getStyleClass().add("selected");
        selectedScenario = scenario;
    }

    private void loadAvailableSimulators() {
        simulatorContainer.getChildren().clear();
        // Add "New Simulator" option tile first
        createSimulatorTile(null);

        File simulatorsDir = new File("simulators/" + selectedMap.getName() + "/" + selectedScenario.getName());
        File[] simulatorFiles = simulatorsDir.listFiles((dir, name) -> name.endsWith(".ser"));
        if (simulatorFiles == null || simulatorFiles.length == 0) {
            return;
        }

        Arrays.sort(simulatorFiles, (file1, file2) -> {
            try {
                String name1 = file1.getName().replace(".ser", "");
                String name2 = file2.getName().replace(".ser", "");
                int num1 = Integer.parseInt(name1.substring(name1.lastIndexOf("_Simulation") + 11));
                int num2 = Integer.parseInt(name2.substring(name2.lastIndexOf("_Simulation") + 11));
                return Integer.compare(num1, num2);
            } catch (NumberFormatException | StringIndexOutOfBoundsException e) {
                System.err.println("Error parsing simulator ID for sorting: " + file1.getName() + " or " + file2.getName());
                e.printStackTrace();
                return 0;
            }
        });

        // Load and create tiles for simulators in sorted order
        for (File simulatorFile : simulatorFiles) {
            String simulatorId = simulatorFile.getName().replace(".ser", "");
            try {
                Simulator simulator = Simulator.loadSimulator(selectedMap.getName(), selectedScenario.getName(), simulatorId);
                if (simulator != null) {
                    createSimulatorTile(simulator);
                }
            } catch (Exception e) {
                System.err.println("Error loading simulator: " + simulatorId + " - " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    private void createSimulatorTile(Simulator simulator) {
        VBox tile = new VBox(10);
        tile.getStyleClass().add("simulator-tile");
        tile.setUserData(simulator);
        ImageView simulatorIcon = new ImageView();
        try {
            Image iconImage = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/images/simulator-tile.png")));
            simulatorIcon.setImage(iconImage);
            simulatorIcon.setFitWidth(80);
            simulatorIcon.setFitHeight(80);
            simulatorIcon.getStyleClass().add("simulator-tile-image");
            simulatorIcon.setPreserveRatio(true);
        } catch (Exception e) {
            Label iconPlaceholder = new Label("🚂");
            iconPlaceholder.setStyle("-fx-font-size: 24pt;");
            tile.getChildren().add(iconPlaceholder);
        }
        Label nameLabel = new Label(simulator == null ? "New Simulator" : simulator.getSimulatorId());
        nameLabel.getStyleClass().add("simulator-tile-title");
        Label descLabel = new Label(simulator == null ? "Start a new simulation" : "Year: " + simulator.getCurrentYear());
        descLabel.getStyleClass().add("simulator-tile-details");
        if (simulatorIcon.getImage() != null) {
            tile.getChildren().add(simulatorIcon);
        }
        tile.getChildren().addAll(nameLabel, descLabel);
        tile.setAlignment(Pos.CENTER);
        tile.setOnMouseEntered(e -> {
            if (!tile.getStyleClass().contains("selected")) {
                tile.setStyle("-fx-background-color: rgba(70, 70, 70, 0.8);");
            }
        });
        tile.setOnMouseExited(e -> {
            if (!tile.getStyleClass().contains("selected")) {
                tile.setStyle("");
            }
        });
        tile.setOnMouseClicked(e -> selectSimulatorTile(tile, simulator));
        simulatorContainer.getChildren().add(tile);
    }

    private void selectSimulatorTile(VBox tile, Simulator simulator) {
        simulatorContainer.getChildren().forEach(node -> {
            node.getStyleClass().remove("selected");
            node.setStyle("");
        });
        tile.getStyleClass().add("selected");
        selectedSimulator = simulator;
        if (simulator == null) {
            handleCreateNewSimulator();
        } else {
            handleStartWithSelectedSimulator();
        }
    }

    private void startGame() {
        if (selectedMap != null && selectedScenario != null && selectedSimulator != null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Simulator.fxml"));
                if (loader.getLocation() == null) {
                    throw new IOException("Simulator.fxml not found at /fxml/Simulator.fxml");
                }
                loader.setControllerFactory(param -> new GameController(simulatorController));
                Parent root = loader.load();
                GameController gameController = loader.getController();

                if (gameController == null) {
                    throw new IllegalStateException("GameController not initialized from FXML");
                }

                gameController.setSimulator(selectedSimulator);

                Stage gameStage = new Stage();
                gameStage.setTitle("Railway Simulator - Game");
                gameStage.setScene(new Scene(root, 800, 600));
                gameStage.show();

                Stage currentStage = (Stage) simulatorSelectionPanel.getScene().getWindow();
                currentStage.close();
            } catch (IOException e) {
                System.err.println("Error loading Simulator.fxml: " + e.getMessage());
                e.printStackTrace();
                showAlert("Error", "Failed to start game: " + e.getMessage(), Alert.AlertType.ERROR);
            } catch (IllegalStateException e) {
                System.err.println("Error initializing GameController: " + e.getMessage());
                e.printStackTrace();
                showAlert("Error", "Failed to initialize game controller: " + e.getMessage(), Alert.AlertType.ERROR);
            }
        } else {
            showAlert("Error", "Map, scenario, or simulator not selected", Alert.AlertType.WARNING);
        }
    }
}