package pt.ipp.isep.dei.Sprint3.domain.constants;


import pt.ipp.isep.dei.Sprint3.domain.Cargo;
import pt.ipp.isep.dei.Sprint3.domain.CargoList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum IndustryEnum {

    ALUMINUM_MILL("Aluminum Mill", new Cargo[]{new Cargo(CargoType.ALUMINUM, 1)}, new CargoType[]{CargoType.BAUXITE}, IndustryTypeEnum.TRANSFORMING),
    AUTO_PLANT("Auto Plant", new Cargo[]{new Cargo(CargoType.AUTOS, 1)}, new CargoType[]{CargoType.STEEL, CargoType.TIRES}, IndustryTypeEnum.TRANSFORMING),
    BAUXITE_MINE("Bauxite Mine", new Cargo[]{new Cargo(CargoType.BAUXITE, 1)}, new CargoType[]{}, IndustryTypeEnum.PRIMARY),
    CHEMICAL_PLANT("Chemical Plant", new Cargo[]{new Cargo(CargoType.CHEMICALS, 1)}, new CargoType[]{}, IndustryTypeEnum.PRIMARY),
    COAL_MINE("Coal Mine", new Cargo[]{new Cargo(CargoType.COAL, 1)}, new CargoType[]{}, IndustryTypeEnum.PRIMARY),
    FERTILIZER_PLANT("Fertilizer Plant", new Cargo[]{new Cargo(CargoType.FERTILIZER, 1)}, new CargoType[]{CargoType.CHEMICALS}, IndustryTypeEnum.TRANSFORMING),
    IRON_MINE("Iron Mine", new Cargo[]{new Cargo(CargoType.IRON, 1)}, new CargoType[]{}, IndustryTypeEnum.PRIMARY),
    RUBBER_FARM("Rubber Farm", new Cargo[]{new Cargo(CargoType.RUBBER, 1)}, new CargoType[]{CargoType.FERTILIZER}, IndustryTypeEnum.TRANSFORMING),
    STEEL_MILL("Steel Mill", new Cargo[]{new Cargo(CargoType.STEEL, 2)}, new CargoType[]{CargoType.COAL, CargoType.IRON}, IndustryTypeEnum.TRANSFORMING),
    TIRE_FACTORY("Tire Factory", new Cargo[]{new Cargo(CargoType.TIRES, 1)}, new CargoType[]{CargoType.RUBBER}, IndustryTypeEnum.TRANSFORMING),
    TOOL_AND_DIE_FACTORY("Tool and Die Factory", new Cargo[]{new Cargo(CargoType.GOODS, 3)}, new CargoType[]{CargoType.IRON, CargoType.STEEL, CargoType.ALUMINUM}, IndustryTypeEnum.TRANSFORMING),
    MUNITIONS_FACTORY("Munitions Factory", new Cargo[]{new Cargo(CargoType.MUNITIONS, 3)}, new CargoType[]{CargoType.CHEMICALS, CargoType.STEEL, CargoType.ALUMINUM}, IndustryTypeEnum.TRANSFORMING),
    WEAPONS_FACTORY("Weapons Factory", new Cargo[]{new Cargo(CargoType.WEAPONS, 3)}, new CargoType[]{CargoType.RUBBER, CargoType.STEEL, CargoType.ALUMINUM}, IndustryTypeEnum.TRANSFORMING);

    private final String name;
    private final CargoList supply;
    private final List<CargoType> demand;
    private final IndustryTypeEnum type;

    IndustryEnum(String name, Cargo[] supply, CargoType[] demand, IndustryTypeEnum type) {
        if (supply == null || demand == null) {
            throw new NullPointerException();
        } else {
            for (Cargo cargo : supply) {
                if (cargo == null) {
                    throw new NullPointerException();
                }
            }
            for (CargoType cargoType : demand) {
                if (cargoType == null) {
                    throw new NullPointerException();
                }
            }
        }
        this.name = name;
        this.supply = new CargoList(supply);
        this.demand = new ArrayList<>(Arrays.asList(demand));
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public CargoList getSupply() {
        return supply;
    }

    public List<CargoType> getDemand() {
        return demand;
    }

    public IndustryTypeEnum getType() {
        return type;
    }

    /**
     * Returns a formatted string of the supply list, showing each cargo type and its frequency.
     *
     * @return A string in the format "CARGO_TYPE (FREQUENCY), CARGO_TYPE (FREQUENCY), ..." or "None" if empty.
     */
    public String getSupplyAsString() {
        if (supply.isEmpty()) {
            return "None";
        }
        return supply.toList().stream()
                .map(cargo -> cargo.getCargoType().toString() + " (" + cargo.getQuantity() + ")")
                .collect(Collectors.joining(", "));
    }

    /**
     * Returns a formatted string of the demand list, showing each cargo type.
     *
     * @return A string in the format "CARGO_TYPE, CARGO_TYPE, ..." or "None" if empty.
     */
    public String getDemandAsString() {
        if (demand.isEmpty()) {
            return "None";
        }
        return demand.stream()
                .map(CargoType::toString)
                .collect(Collectors.joining(", "));
    }

    public static List<IndustryEnum> getTransformingIndustries() {
        List<IndustryEnum> transformingIndustries = new ArrayList<>();
        for(IndustryEnum industry : IndustryEnum.values()) {
            if(industry.getType() == IndustryTypeEnum.TRANSFORMING) {
                transformingIndustries.add(industry);
            }
        }
        return transformingIndustries;
    }
}

