package pt.ipp.isep.dei.Sprint3.domain;

import pt.ipp.isep.dei.Sprint3.domain.constants.CargoType;

import java.io.Serializable;
import java.util.List;

public class PortBehavior implements Serializable {
    private static final long serialVersionUID = 1L;
    private CargoList imports;
    private List<CargoType> exports;
    private CargoList supply;
    private List<CargoType> demand;

    public PortBehavior(CargoList imports, List<CargoType> exports, CargoList supply, List<CargoType> demand) {
        if(imports == null) {
            throw new NullPointerException("imports list cannot be null.");
        } else {
            for(Cargo cargo : imports.toList()) {
                if(cargo == null) {
                    throw new NullPointerException("import cargo cannot be null.");
                }
            }
        }
        if(exports == null) {
            throw new NullPointerException("exports list cannot be null.");
        } else {
            for(CargoType cargoType : exports) {
                if(cargoType == null) {
                    throw new NullPointerException("export cargo cannot be null.");
                }
            }
        }
        if(supply == null) {
            throw new NullPointerException("supply cannot be null.");
        } else {
            for(Cargo cargo : supply.toList()) {
                if(cargo == null) {
                    throw new NullPointerException("supply cargo cannot be null.");
                }
            }
        }
        if(demand == null) {
            throw new NullPointerException("demand cannot be null.");
        } else {
            for(CargoType cargoType : demand) {
                if(cargoType == null) {
                    throw new NullPointerException("demand cargo cannot be null.");
                }
            }
        }
        this.imports = imports;
        this.exports = exports;
        this.supply = supply;
        this.demand = demand;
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
}
