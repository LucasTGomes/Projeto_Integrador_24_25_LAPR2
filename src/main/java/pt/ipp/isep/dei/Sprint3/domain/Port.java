package pt.ipp.isep.dei.Sprint3.domain;

import pt.ipp.isep.dei.Sprint3.domain.constants.CargoType;
import pt.ipp.isep.dei.Sprint3.domain.constants.IndustryTypeEnum;

import java.util.List;

public class Port extends Element implements CargoGenerator {
    private CargoList imports;
    private List<CargoType> exports;
    private CargoList supply;
    private List<CargoType> demand;
    private CargoList supplyStorage;
    private CargoList demandStorage;

    public Port(int posX, int posY) {
        super(posX, posY);
    };

    public Port(Port other, Scenario scenario) {
        super(other.getX(), other.getY());
        PortBehavior portBehavior = scenario.getPortBehavior();
        this.imports = portBehavior.getImports();
        this.exports = portBehavior.getExports();
        this.supply = portBehavior.getSupply();
        this.demand = portBehavior.getDemand();
        this.supplyStorage = new CargoList();
        this.demandStorage = new CargoList();
    }

    public CargoList getImports() {
        return this.imports;
    }

    public List<CargoType> getExports() {
        return this.exports;
    }

    public CargoList getSupply() {
        return this.supply;
    }

    public List<CargoType> getDemand() {
        return this.demand;
    }

    public CargoList getCargo() {
        return this.supplyStorage;
    }

    public void changeImports(CargoList scenarioAffectedCargo) {
        for(Cargo affectedCargo : scenarioAffectedCargo.toList()) {
            CargoType affectedCargoType = affectedCargo.getCargoType();
            this.imports.changeQuantity(affectedCargoType, affectedCargo.getQuantity());
        }
    }

    public void changeSupply(CargoList scenarioAffectedCargo) {
        for(Cargo affectedCargo : scenarioAffectedCargo.toList()) {
            CargoType affectedCargoType = affectedCargo.getCargoType();
            this.supply.changeQuantity(affectedCargoType, affectedCargo.getQuantity());
        }
    }

    public void generateImports() {
        this.supplyStorage.increase(this.imports);
    }

    private int getLowestDemandListQuantity() {
        return this.demandStorage.getLowestQuantity();
    }

    private void consumeDemandList(int valueToDeduct) {
        this.demandStorage.decreaseAll(valueToDeduct);
    }

    public void generateSupply() {
        if(demandStorage.containsCargo(this.demand)) {
            int lowestQuantity = this.getLowestDemandListQuantity();
            this.consumeDemandList(lowestQuantity);
            this.supplyStorage.increaseAll(lowestQuantity);
        }
    }

    public boolean receiveDemand(Cargo incomingCargo) {
        if(this.demand.contains(incomingCargo.getCargoType()) && incomingCargo.getQuantity() > 0) {
            this.demandStorage.increase(incomingCargo);
            return true;
        } else {
            return false;
        }
    }
}
