
package pt.ipp.isep.dei.Sprint3.ui.console;

import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;
import pt.ipp.isep.dei.Sprint3.controller.BuyLocomotiveController;
import pt.ipp.isep.dei.Sprint3.domain.constants.LocomotiveEnum;
import pt.ipp.isep.dei.Sprint3.ui.console.utils.Utils;

import java.util.ArrayList;
import java.util.List;

public class BuyLocomotiveUI implements Runnable {
    private final BuyLocomotiveController controller;
    private String locomotiveName;
    private String trainName;

    public BuyLocomotiveUI(SimulatorController simulatorController) {
        this.controller = new BuyLocomotiveController(simulatorController);
    }

    private LocomotiveEnum displayListAndSelectLocomotive() {
        List<LocomotiveEnum> availableLocomotives = controller.getAvailableLocomotives();
        List<String> availableLocomotiveNames = new ArrayList<>();
        for (LocomotiveEnum locomotive : availableLocomotives) {
            availableLocomotiveNames.add(locomotive.getType());
        }
        int locomotiveIndex = Utils.showAndSelectIndex(availableLocomotiveNames, "\n\n--- LOCOMOTIVE LIST ------------------------");
        return (locomotiveIndex != -1) ? availableLocomotives.get(locomotiveIndex) : null;
    }

    private void displaySelectedLocomotive(LocomotiveEnum locomotive) {
        System.out.print("\n\n--- LOCOMOTIVE MENU ------------------------\n");
        System.out.print(locomotive);
    }

    private String showSelectedLocomotive(LocomotiveEnum locomotive) {
        StringBuilder result = new StringBuilder();
        result.append("\n\n--- LOCOMOTIVE MENU ------------------------\n");
        result.append(locomotive);
        return result.toString();
    }

    private boolean requestPurchaseOption(LocomotiveEnum locomotive) {
        List<String> options = new ArrayList<>();
        options.add("Yes");
        int option = Utils.showAndSelectIndex(options, this.showSelectedLocomotive(locomotive) + "\nWould you like to purchase the locomotive?");
        return (option == 0);
    }

    public boolean validateTrainName(String trainName) {
        if (trainName != null && !trainName.isBlank()) {
            char[] fileChars = trainName.toCharArray();
            for (char c : fileChars) {
                if (!Character.isLetterOrDigit(c) && !(c == ' ')) {
                    return false;
                }
            }
            return true;
        } else {
            return false;
        }
    }

    private String requestTrainName(LocomotiveEnum locomotive) {
        String userInput;
        boolean success = true;
        do {
            this.displaySelectedLocomotive(locomotive);
            userInput = Utils.readLineFromConsoleLoop("\nEnter a valid name for the train: ", success);
            success = (this.validateTrainName(userInput));
        } while (!success);
        return userInput;
    }

    private boolean requestPurchaseConfirmation(LocomotiveEnum locomotive) {
        List<String> options = new ArrayList<>();
        options.add("Yes");
        int option = Utils.showAndSelectIndex(options, this.showSelectedLocomotive(locomotive) + "\nConfirm purchase?");
        return (option == 0);
    }

    public void run() {

        boolean purchaseSelected = false;
        boolean purchaseSuccessful = false;
        boolean cancelSelected;
        LocomotiveEnum locomotive;
        do {
            cancelSelected = false;
            locomotive = this.displayListAndSelectLocomotive();
            if(locomotive != null) {
                this.locomotiveName = locomotive.getType();
                purchaseSelected = this.requestPurchaseOption(locomotive);
            } else {
                System.out.println("No locomotive selected");
                cancelSelected = true;
            }
            if(purchaseSelected) {
                this.trainName = this.requestTrainName(locomotive);
                purchaseSelected = this.requestPurchaseConfirmation(locomotive);
                if (purchaseSelected) {

                    purchaseSuccessful = this.controller.buyLocomotive(this.locomotiveName, this.trainName);
                    if (purchaseSuccessful) {
                        System.out.println("Locomotive purchased successfully!");
                        System.out.println("Current Budget: " + this.controller.getCurrentSimulator().getCurrentBudget() + ("$"));
                    }
                    else {
                        System.out.println("Could not purchase the locomotive. No budget available for this operation.");
                    }
                }
            }
        } while(!purchaseSelected && !cancelSelected && !purchaseSuccessful);
    }
}






