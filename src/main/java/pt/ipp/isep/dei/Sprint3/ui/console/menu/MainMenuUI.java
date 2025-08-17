package pt.ipp.isep.dei.Sprint3.ui.console.menu;

import pt.ipp.isep.dei.Sprint3.MDISC.Main;
import pt.ipp.isep.dei.Sprint3.ui.console.authorization.AuthenticationUI;
import pt.ipp.isep.dei.Sprint3.ui.console.utils.Utils;

import java.util.ArrayList;
import java.util.List;

public class MainMenuUI implements Runnable {

    public MainMenuUI() {}

    public void run() {
        System.out.println("                 _-====-__-======-__-========-_____-============-__\n" +
                "               _(                                                 _)\n" +
                "            OO(                     All Aboard!!                    )_\n" +
                "           0  (_                                                   _)\n" +
                "         o0     (_                                                _)\n" +
                "        o         '=-___-===-_____-========-___________-===-dwb-='\n" +
                "      .o                                _________\n" +
                "     . ______          ______________  |         |      _____\n" +
                "   _()_||__|| ________ |            |  |_________|   __||___||__\n" +
                "  (G054 1995| |      | |            | __Y______00_| |_         _|\n" +
                " /-OO----OO\"\"=\"OO--OO\"=\"OO--------OO\"=\"OO-------OO\"=\"OO-------OO\"=P");
        List<MenuItem> options = new ArrayList<>();
        options.add(new MenuItem("Do Login", new AuthenticationUI()));
        //options.add(new MenuItem("Run Simulator", new PlayerUI()));
        options.add(new MenuItem("Know the Development Team", new DevTeamUI()));
        options.add(new MenuItem("Run MDISC User Stories", new Main()));
        int option;
        do {
            option = Utils.showAndSelectIndex(options, "\n\n--- MAIN MENU --------------------------");
            if((option >= 0) && (option < options.size())) {
                options.get(option).run();
            }
            if(option ==-1){
                System.exit(0);
            }
        } while (option != -1);
    }
}