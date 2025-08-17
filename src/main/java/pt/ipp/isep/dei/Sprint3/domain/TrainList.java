package pt.ipp.isep.dei.Sprint3.domain;

import pt.ipp.isep.dei.Sprint3.domain.constants.LocomotiveEnum;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TrainList implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<Train> trains;

    public TrainList() {
        this.trains = new ArrayList<>();
    }

    public boolean add(Train train) {
        return this.trains.add(train);
    }

    public Train get(int index) {
        return this.trains.get(index);
    }

    public List<Train> toList() {
        return this.trains;
    }

    private List<LocomotiveEnum> getLocomotivesOfTrains() {
        List<LocomotiveEnum> locomotives = new ArrayList<>();
        for(Train train : this.trains) {
            LocomotiveEnum newLocomotive = train.getLocomotive();
            if(!locomotives.contains(newLocomotive)) {
                locomotives.add(newLocomotive);
            }
        }
        return locomotives;
    }

    public LocomotiveEnum getGroupedListLocomotive() {
        List<LocomotiveEnum> locomotives = this.getLocomotivesOfTrains();
        return (locomotives.size() == 1) ? locomotives.get(0) : null;
    }

    public TrainList getSubListByLocomotive(LocomotiveEnum locomotive) {
        TrainList subList = new TrainList();
        for(Train train : this.trains) {
            if(train.getLocomotive().equals(locomotive)) {
                subList.add(train);
            }
        }
        return subList;
    }

    public List<TrainList> groupAndSortTrains() {
        List<TrainList> sortedGroupedTrainLists = new ArrayList<>();
        List<LocomotiveEnum> locomotives = this.getLocomotivesOfTrains();
        for(LocomotiveEnum locomotive : locomotives) {
            TrainList newTrainList = this.getSubListByLocomotive(locomotive);
            newTrainList.sortTrainsByName();
            sortedGroupedTrainLists.add(newTrainList);
        }
        return sortedGroupedTrainLists;
    }

    public void sortTrainsByName() {
        Collections.sort(this.trains);
    }
}
