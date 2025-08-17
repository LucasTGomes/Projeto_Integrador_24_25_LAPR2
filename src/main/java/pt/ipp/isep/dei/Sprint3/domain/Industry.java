package pt.ipp.isep.dei.Sprint3.domain;

import pt.ipp.isep.dei.Sprint3.domain.constants.CargoType;
import pt.ipp.isep.dei.Sprint3.domain.constants.IndustryTypeEnum;

import java.io.Serializable;
import java.util.List;
import java.util.stream.Collectors;

public class Industry extends Element implements CargoGenerator, Serializable {
    private IndustryTypeEnum industryType;
    private final String name;
    private final CargoList supply;
    private final List<CargoType> demand;
    private CargoList supplyStorage;
    private CargoList demandStorage;

    public Industry(String name, CargoList supply, List<CargoType> demand, CargoList cargoList, IndustryTypeEnum industryType, int x, int y) {
        super(x, y);
        this.industryType = industryType;
        this.name = name;
        this.supply = supply;
        this.demand = demand;
    }

    public Industry(Industry other) {
        super(other.getX(), other.getY());
        this.industryType = other.getIndustryType();
        this.name = other.getName();
        this.supply = other.getSupply();
        this.demand = other.getDemand();
        this.supplyStorage = this.initializeSupplyStorage();
        this.demandStorage = this.initializeDemandStorage();
    }

    private CargoList initializeSupplyStorage() {
        CargoList result = new CargoList();
        for(Cargo cargo : this.supply.toList()) {
            CargoType cargoType = cargo.getCargoType();
            result.add(new Cargo(cargoType, 0));
        }
        return result;
    }

    private CargoList initializeDemandStorage() {
        CargoList result = new CargoList();
        for(CargoType cargoType : this.demand) {
            result.add(new Cargo(cargoType, 0));
        }
        return result;
    }

    public CargoList getSupply() {
        return this.supply;
    }

    public String getDemandString() {
        return this.demand.stream().map(CargoType::toString).collect(Collectors.joining(", "));
    }

    public List<CargoType> getDemand() {
        return this.demand;
    }

    public IndustryTypeEnum getIndustryType() {
        return this.industryType;
    }

    public String getName() {
        return this.name;
    }

    public void setIndustryType(IndustryTypeEnum industryType) {
        this.industryType = industryType;
    }

    private int getLowestDemandListQuantity() {
        if(this.industryType == IndustryTypeEnum.TRANSFORMING) {
            return this.demandStorage.getLowestQuantity();
        } else {
            return -1;
        }
    }

    private boolean consumeDemandList(int valueToDeduct) {
        if(this.industryType == IndustryTypeEnum.TRANSFORMING) {
            this.demandStorage.decreaseAll(valueToDeduct);
            return true;
        } else {
            return false;
        }
    }

    public CargoList getCargo() {
        return this.supplyStorage;
    }

    public void changeSupply(CargoList scenarioAffectedCargo) {
        for(Cargo affectedCargo : scenarioAffectedCargo.toList()) {
            CargoType affectedCargoType = affectedCargo.getCargoType();
            this.supply.changeQuantity(affectedCargoType, affectedCargo.getQuantity());
        }
    }

    public void generateSupply() {
        if(this.industryType == IndustryTypeEnum.PRIMARY) {
            this.supplyStorage.increase(this.getSupply());
        } else if(this.industryType == IndustryTypeEnum.TRANSFORMING) {
            if(demandStorage.containsCargo(this.demand)) {
                int lowestQuantity = this.getLowestDemandListQuantity();
                this.consumeDemandList(lowestQuantity);
                this.supplyStorage.increaseAll(lowestQuantity);
            }
        }
    }

    public boolean receiveDemand(Cargo incomingCargo) {
        if(this.industryType == IndustryTypeEnum.TRANSFORMING && this.demand.contains(incomingCargo.getCargoType()) && incomingCargo.getQuantity() > 0) {
            this.demandStorage.increase(incomingCargo);
            return true;
        } else {
            return false;
        }
    }
}
