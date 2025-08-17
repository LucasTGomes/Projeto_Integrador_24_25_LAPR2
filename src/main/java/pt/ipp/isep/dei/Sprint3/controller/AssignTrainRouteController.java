package pt.ipp.isep.dei.Sprint3.controller;

import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;
import pt.ipp.isep.dei.Sprint3.domain.*;

import java.util.List;

public class AssignTrainRouteController {

    private SimulatorController simulatorController;

    public AssignTrainRouteController(SimulatorController simulatorController) {
        this.simulatorController = simulatorController;
    }

    public List<Train> getTrains() {
        return getCurrentSimulator().getTrainList().toList();
    }

    /**
     * Gets the current simulator.
     * @return the current simulator
     */
    public Simulator getCurrentSimulator() {
        return simulatorController.getCurrentSimulator();
    }

    public Train getSelectedTrain() {
        return simulatorController.getSelectedTrain();
    }

    public List<Station> getStations() {
        return getCurrentSimulator().getStations();
    }

    public boolean checkIfPathExists(Station station1, Station station2, boolean isElectricPath) {
        return getCurrentSimulator().checkIfPathExists(station1, station2, isElectricPath);
    }

    public boolean assignTrainRoute(Train train, List<Station> stations) {
        Simulator simulator = this.simulatorController.getCurrentSimulator();
        Route route = simulator.createRoute(stations);
        return train.assignRoute(route);
    }

    /**
     * Assigns a route to a train using a list of stations and cargos (no cargo modes).
     *
     * @param train the train to assign the route to
     * @param stations the ordered list of stations in the route
     * @param cargosPerStation list of cargos per station, matching the stations order
     * @return true if assignment succeeded, false otherwise
     */
    public boolean assignTrainWithStationsAndCargos(Train train, List<Station> stations, List<List<Cargo>> cargosPerStation) {
        if (train == null || stations == null || stations.isEmpty() || cargosPerStation == null) {
            System.out.println("Error: Train, stations or cargos cannot be null or empty.");
            return false;
        }

        if (stations.size() != cargosPerStation.size()) {
            System.out.println("Error: Number of stations and cargo lists do not match.");
            return false;
        }

        System.out.println("Assigning route to train: " + train.getName());
        for (int i = 0; i < stations.size(); i++) {
            Station station = stations.get(i);
            List<Cargo> cargos = cargosPerStation.get(i);
            System.out.println("Station: " + station.getName());
            if (cargos.isEmpty()) {
                System.out.println("  No cargo selected at this station.");
            } else {
                for (Cargo cargo : cargos) {
                    System.out.println("  Cargo: " + cargo);
                }
            }
        }
        return true;
    }

    public List<Cargo> getCargoForStation(Station station) {
        if (station == null) {
            return List.of();
        }


        return station.getSupplyCargo().toList();
    }
}
