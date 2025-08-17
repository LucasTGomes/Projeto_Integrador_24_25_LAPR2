package pt.ipp.isep.dei.Sprint3.ui.console.menu;

import pt.ipp.isep.dei.Sprint3.domain.Map;
import pt.ipp.isep.dei.Sprint3.domain.Scenario;
import pt.ipp.isep.dei.Sprint3.domain.Simulator;
import pt.ipp.isep.dei.Sprint3.repository.Repositories;
import pt.ipp.isep.dei.Sprint3.ui.console.utils.Utils;

import java.util.ArrayList;
import java.util.List;


/**
 * User interface for player interactions in the railway simulator.
 */
public class GameContextUI implements Runnable {
    private Scenario scenario;
    private Simulator simulator;

    /**
     * Constructs a GameContextUI.
     */
    public GameContextUI() {
    }

    @Override
    public void run() {
        System.out.println("\n\n--- GAME MENU ------------------------\n");

        try {
            // Show player menu
            List<MenuItem> options = new ArrayList<>();
            options.add(new MenuItem("Start Game", new PlayerUI()));
            int option = Utils.showAndSelectIndex(options, "Select an option:");
            if ((option >= 0) && (option < options.size())) {
                options.get(option).run();
                run(); // Loop back to menu
            } else {
                MainMenuUI mainMenuUI = new MainMenuUI();
                mainMenuUI.run();
            }

        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
            MainMenuUI mainMenuUI = new MainMenuUI();
            mainMenuUI.run();
        }
    }
}
