package pt.ipp.isep.dei.Sprint3.domain;

import pt.ipp.isep.dei.Sprint3.domain.constants.CargoType;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CargoList implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<Cargo> cargoList;

    public CargoList() {
        this.cargoList = new ArrayList<>();
    }

    public CargoList(Cargo[] cargoList) {
        this.cargoList = new ArrayList<>(Arrays.asList(cargoList));
    }

//    public void add(Cargo newCargo) {
//        if(newCargo != null) {
//            this.cargoList.add(newCargo);
//        }
//    }

    public boolean add(CargoType cargoType, int frequency) {
        if(cargoType != null && frequency > 0 && frequency <= 100) {
            this.cargoList.add(new Cargo(cargoType, frequency));
            return true;
        } else {
            return false;
        }
    }

    public boolean add(Cargo cargo) {
        if(cargo != null) {
            this.cargoList.add(cargo);
            return true;
        } else {
            return false;
        }
    }

    public boolean add(CargoList otherCargoList) {
        if(otherCargoList != null) {
            for(Cargo cargo : otherCargoList.toList()) {
                if(!this.add(cargo)) {
                    return false;
                }
            }
        } else {
            return false;
        }
        return true;
    }

    public void increase(Cargo cargo) {
        if(cargo != null) {
            boolean cargoTypeExists = false;
            CargoType cargoType = cargo.getCargoType();
            for(Cargo existingCargo : this.cargoList) {
                if(existingCargo.getCargoType().equals(cargoType)) {
                    cargoTypeExists = existingCargo.increaseQuantity(cargo.getQuantity());
                }
            }
            if(!cargoTypeExists) {
                this.add(cargo.getCargoType(), cargo.getQuantity());
            }
        }
    }

    public void increase(CargoList cargoList) {
        if(cargoList != null) {
            for(Cargo cargo : cargoList.toList()) {
                increase(cargo);
            }
        }
    }

    public void increaseAll(int quantity) {
        for(Cargo cargo : this.cargoList) {
            cargo.increaseQuantity(quantity);
        }
    }

    public void decreaseAll(int quantity) {
        for(Cargo cargo : this.cargoList) {
            cargo.decreaseQuantity(quantity);
        }
    }

    public void changeQuantity(CargoType cargoType, int newQuantity) {
        for(Cargo cargo : this.cargoList) {
            if(cargo.getCargoType().equals(cargoType)) {
                cargo.setQuantity(newQuantity);
            }
        }
    }

    public int getLowestQuantity() {
        int lowest = -1;
        for(Cargo cargo : this.cargoList) {
            if(lowest == -1 || cargo.getQuantity() < lowest) {
                lowest = cargo.getQuantity();
            }
        }
        return lowest;
    }

    public int size() {
        return this.cargoList.size();
    }

    public int cargoSize() {
        int result = 0;
        for(Cargo cargo : this.cargoList) {
            result += cargo.getQuantity();
        }
        return result;
    }

    public boolean isEmpty() {
        return this.cargoList.isEmpty();
    }

    public CargoList cloneList() {
        CargoList result = new CargoList();
        for(Cargo cargo : this.cargoList) {
            result.increase(cargo);
        }
        return result;
    }

    public void emptyCargo() {
        for(Cargo cargo : this.cargoList) {
            cargo.setQuantity(0);
        }
    }

    public List<Cargo> toList() {
        return this.cargoList;
    }

    public boolean containsCargo(List<CargoType> demand) {
        for(CargoType otherCargoType : demand) {
            boolean hasCargoType = false;
            for(Cargo cargo : this.cargoList) {
                if(cargo.getCargoType().equals(otherCargoType)) {
                    if(cargo.getQuantity() < 1) {
                        return false;
                    }
                    hasCargoType = true;
                }
            }
            if(!hasCargoType) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < this.cargoList.size(); i++) {
            sb.append(this.cargoList.get(i));
            if(i < this.cargoList.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }
}
