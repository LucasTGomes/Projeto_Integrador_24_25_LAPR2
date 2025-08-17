package pt.ipp.isep.dei.Sprint3;

import pt.ipp.isep.dei.Sprint3.ui.console.menu.MainMenuUI;

public class Main {
    public static void main(String[] args) {
        Bootstrap bootstrap = new Bootstrap();
        bootstrap.run();

        try {
            MainMenuUI menu = new MainMenuUI();
            menu.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}