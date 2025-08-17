package pt.ipp.isep.dei.Sprint3.domain.constants;

public enum CargoModeEnum {
    FULL, //the train can only depart when full loaded
    HALF, //the train departs as soon it has half of carriages loaded
    AVAILABLE; //the train departs with available cargoes in the station
}
