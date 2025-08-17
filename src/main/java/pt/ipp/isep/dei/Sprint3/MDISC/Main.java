package pt.ipp.isep.dei.Sprint3.MDISC;

import pt.ipp.isep.dei.Sprint3.MDISC.US013.MainUS013;
import pt.ipp.isep.dei.Sprint3.MDISC.US014.MainUS014;
import pt.ipp.isep.dei.Sprint3.MDISC.US027.MainUS027;


import java.util.Scanner;


public class Main implements Runnable {
    public void run() {
        Scanner input = new Scanner(System.in);

        System.out.println("=============================================");
        System.out.println("        Railway Network System Menu          ");
        System.out.println("=============================================");
        System.out.println("1. Execute functionality from US013");
        System.out.println("2. Execute functionality from US014");
        System.out.println("3. Execute functionality from US027");
        System.out.print(">> ");

        int choice;
        try {

            choice = Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid choice. Please enter a number (0, 1, or 2). Program exiting.");
            input.close();
            return;
        }

        switch (choice) {
            case 1:
                System.out.println("You selected: Execute functionality from US013");
                MainUS013 menu013 = new MainUS013();
                menu013.run();
                break;
            case 2:
                System.out.println("You selected: Execute functionality from US014");
                MainUS014 menu014 = new MainUS014();
                menu014.run();
                break;
            case 3:
                System.out.println("You selected: Execute functionality from US027");
                MainUS027 menu027 = new MainUS027();
                menu027.run();
                return;
            default:
                System.out.println("Invalid choice. Please select a valid option (1, 2, or 3). Program exiting.");
                input.close();
        }
    }
}
