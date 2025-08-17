package pt.ipp.isep.dei.Sprint3.domain;


import java.io.Serializable;

/**
 * Represents an element that can exist on a cell within a map.
 * Examples of such elements include a City, an Industry, or a Station.
 *
 * Each element is positioned on the map with specific x and y coordinates
 * and holds a unique identifier (id).
 */
public abstract class Element implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * The unique identifier of the element. Defaults to -1 and is incremented for each created element.
     */
    private static int idCounter = 0;
    private final int id;
    /**
     * The X-coordinate of the element's position on the map.
     */
    private int x;
    /**
     * The Y-coordinate of the element's position on the map.
     */
    private int y;

    public Element() {
        this.id =idCounter++;
    }

    /**
     * Constructor for creating an element with specified map coordinates.
     */
    public Element(int x, int y) {
        this.id = idCounter++;
        this.x = x;
        this.y = y;
    }

    /**
     * Retrieves the unique identifier of the element.
     *
     * @return The element's ID.
     */
    public int getId() {
        return id;
    }

    /**
     * Retrieves the X-coordinate of the element's position.
     *
     * @return The X-coordinate of the element.
     */
    public int getX() {
        return x;
    }

    /**
     * Retrieves the Y-coordinate of the element's position.
     *
     * @return The Y-coordinate of the element.
     */
    public int getY() {
        return y;
    }

    /**
     * Updates the X-coordinate of the element.
     *
     * @param x The new X-coordinate of the element.
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Updates the Y-coordinate of the element.
     *
     * @param y The new Y-coordinate of the element.
     */
    public void setY(int y) {
        this.y = y;
    }

    public CargoList createNewCargoList() {
        return new CargoList();
    }
}
