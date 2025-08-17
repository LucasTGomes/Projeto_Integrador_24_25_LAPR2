package pt.ipp.isep.dei.Sprint3.domain;

import pt.ipp.isep.dei.Sprint3.domain.constants.CargoType;

import java.io.Serializable;
import java.util.Objects;


public class Cargo implements Serializable {
    private static final long serialVersionUID = 1L;
    private int quantity;
    private final CargoType cargoType;

    public Cargo(CargoType cargoType, int quantity) {
        if(cargoType == null) {
            throw new NullPointerException();
        }
        this.cargoType = cargoType;
        this.quantity = quantity;
    }

    public CargoType getCargoType() {
        return this.cargoType;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public void setQuantity(int quantity) {
        if(quantity >= 0) {
            this.quantity = quantity;
        }
    }

    public boolean increaseQuantity(int value) {
        if(value > 0) {
            this.quantity += value;
            return true;
        } else {
            return false;
        }
    }

    public boolean decreaseQuantity(int value) {
        if(value > 0) {
            this.quantity = (value < this.quantity) ? quantity - value : 0;
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        return String.format("(%d) %s", this.quantity, this.cargoType);
    }
}
