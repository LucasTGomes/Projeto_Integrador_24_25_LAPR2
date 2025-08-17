

package pt.ipp.isep.dei.Sprint3.ui.console.menu;

import pt.ipp.isep.dei.Sprint3.ui.console.*;
import pt.ipp.isep.dei.Sprint3.ui.console.utils.Utils;

import java.util.ArrayList;
import java.util.List;

public class EditorUI implements Runnable {
    @Override
    public void run() {
        List<MenuItem> options = new ArrayList<>();
        options.add(new MenuItem("Create Map (US01)", new CreateMapUI()));
        options.add(new MenuItem("Add Industry (US02)", new AddIndustryUI()));
        options.add(new MenuItem("Add City (US03)", new AddCityUI()));
        options.add(new MenuItem("Create Scenario (US04)", new CreateScenarioUI()));
        options.add(new MenuItem("Load available Scenarios (US22)", new LoadScenarioUI()));
        int option = Utils.showAndSelectIndex(options, "\n\n--- EDITOR MENU ------------------------\n");
        if((option >= 0) && (option < options.size())) {
            options.get(option).run();
        }else{
            MainMenuUI mainMenuUI = new MainMenuUI();
            mainMenuUI.run();
        }
    }
}




