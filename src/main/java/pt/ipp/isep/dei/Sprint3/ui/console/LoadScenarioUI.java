package pt.ipp.isep.dei.Sprint3.ui.console;

import pt.ipp.isep.dei.Sprint3.controller.CreateMapController;
import pt.ipp.isep.dei.Sprint3.controller.CreateScenarioController;
import pt.ipp.isep.dei.Sprint3.controller.LoadScenarioController;
import pt.ipp.isep.dei.Sprint3.domain.Map;
import pt.ipp.isep.dei.Sprint3.domain.Scenario;
import pt.ipp.isep.dei.Sprint3.ui.console.menu.EditorUI;
import pt.ipp.isep.dei.Sprint3.ui.console.utils.Utils;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class LoadScenarioUI implements Runnable{

    private LoadScenarioController controller;
    private String mapName;
    private String scenarioName;

    public LoadScenarioUI () {
        this.controller = new LoadScenarioController();
    }

    @Override
    public void run() {
        if(requestData()) {
            submitData();
            EditorUI editorUI = new EditorUI();
            editorUI.run();
        }else{
            EditorUI editorUI = new EditorUI();
            editorUI.run();
        }
    }

    private boolean requestData() {
        try {
            this.mapName = requestMapName();
            this.scenarioName = requestScenarioName();
            return true;
        } catch(RuntimeException e) {
            return false;
        }
    }

    private String requestMapName() {
            List<Map> repoMaps = this.controller.getMapList();
            List<String> mapNames = new ArrayList<>();

            for (Map map : repoMaps) {
                mapNames.add(map.getName());
            }

            File mapsDir = new File("maps");
            if (!mapsDir.exists()) {
                mapsDir.mkdir();
            }

            File[] mapFiles = mapsDir.listFiles((dir, name) -> name.endsWith(".ser"));
            if (mapFiles != null) {
                for (File file : mapFiles) {
                    String fileName = file.getName().replace(".ser", "");

                    boolean existsInRepo = false;
                    for (Map map : repoMaps) {
                        if (map.getName().equals(fileName)) {
                            existsInRepo = true;
                            break;
                        }
                    }

                    if (!existsInRepo && !mapNames.contains(fileName)) {
                        mapNames.add(fileName);
                    }
                }
            }

            if (mapNames.isEmpty()) {
                System.out.println("\nError: No maps available! Please create or load a map first.");
                throw new IllegalStateException();
            }

            int option = Utils.showAndSelectIndex(mapNames, "Select the map:");
            return mapNames.get(option);
    }

    private String requestScenarioName() {
        List<Scenario> repositoryScenarios = controller.getMapByName(mapName).get().getScenarios();
        List<String> scenarioNames = new ArrayList<>();

        for (Scenario scenario : repositoryScenarios) {
            if (scenario != null && scenario.getName() != null) {
                scenarioNames.add(scenario.getName());
            }
        }

        File scenarioDir = new File("scenarios/" + mapName);
        if (scenarioDir.exists()) {
            File[] scenarioFiles = scenarioDir.listFiles((dir, name) -> name.endsWith(".ser"));
            if (scenarioFiles != null) {
                for (File file : scenarioFiles) {
                    String name = file.getName().replace(".ser", "");
                    boolean alreadyExists = false;
                    for (String existing : scenarioNames) {
                        if (existing.equals(name)) {
                            alreadyExists = true;
                            break;
                        }
                    }
                    if (!alreadyExists) {
                        scenarioNames.add(name);
                    }
                }
            }
        }

        if (scenarioNames.isEmpty()) {
            System.out.println("\nError: No scenarios available! Create a scenario first.");
            throw new IllegalStateException();
        }

        int option = Utils.showAndSelectIndex(scenarioNames, "Select the scenario:");
        return scenarioNames.get(option);

    }

    private void submitData() {
        Scenario currentScenario = this.controller.getMapByName(this.mapName).get().getScenarioByName(scenarioName);
        System.out.println("Loading scenario: " );
        System.out.printf("Scenario Name: %s\nDescription: %s\nStart Year: %d\nStarting Budget: %d$", currentScenario.getName(), currentScenario.getDescription(), currentScenario.getStartYear(), currentScenario.getStartBudget());
    }
}
