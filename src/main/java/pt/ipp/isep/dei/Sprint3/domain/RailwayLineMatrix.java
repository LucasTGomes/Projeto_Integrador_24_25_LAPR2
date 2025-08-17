package pt.ipp.isep.dei.Sprint3.domain;

import java.io.Serializable;

public class RailwayLineMatrix implements Serializable {
    private static final long serialVersionUID = 1L;
    private RailwayLine[][] matrix;

    public RailwayLineMatrix(int sizeX, int sizeY) {
        if(sizeX <= 0 || sizeY <= 0) {
            throw new IllegalArgumentException("Dimensions must be positive");
        }
        this.matrix = new RailwayLine[sizeX][sizeY];
    }

    public RailwayLine get(int posX, int posY) {
        return this.matrix[posY][posX];
    }

    public boolean add(int posX, int posY, RailwayLine line) {
        if(posX <= 0 || posX > matrix.length || posY <= 0 || posY > matrix[0].length || line == null) {
            return false;
        }
        this.matrix[posY][posX] = line;
        return true;
    }

    public boolean remove(int posX, int posY) {
        if(posX <= 0 || posX > matrix.length || posY <= 0 || posY > matrix[0].length) {
            return false;
        }
        this.matrix[posY][posX] = null;
        return true;
    }
}
