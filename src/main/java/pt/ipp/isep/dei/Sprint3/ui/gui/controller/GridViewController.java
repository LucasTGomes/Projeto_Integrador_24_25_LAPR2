package pt.ipp.isep.dei.Sprint3.ui.gui.controller;

import javafx.scene.layout.Pane;
import javafx.scene.layout.GridPane;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import pt.ipp.isep.dei.Sprint3.domain.*;

import java.net.URL;
import java.util.ResourceBundle;

public class GridViewController {
    private final Pane container;
    private GridPane gridPane;
    private Simulator simulator;
    private final double defaultSize = 600.0;
    private final int defaultGridSize = 10;

    public GridViewController(Pane container) {
        this.container = container;
        initializeGrid();
    }

    private void initializeGrid() {
        if (gridPane != null) {
            container.getChildren().remove(gridPane);
        }
        gridPane = new GridPane();
        gridPane.setPrefSize(defaultSize, defaultSize);
        gridPane.setHgap(0);
        gridPane.setVgap(0);
        gridPane.setGridLinesVisible(false);

        double cellSize = defaultSize / defaultGridSize;
        for (int y = 0; y < defaultGridSize; y++) {
            for (int x = 0; x < defaultGridSize; x++) {
                Rectangle cell = new Rectangle(cellSize, cellSize);
                cell.getStyleClass().add("grid-cell");
                GridPane.setRowIndex(cell, y);
                GridPane.setColumnIndex(cell, x);
                gridPane.getChildren().add(cell);
            }
        }
        container.getChildren().add(gridPane);
    }

    public void setSimulator(Simulator simulator) {
        this.simulator = simulator;
        if (simulator != null) {
            updateGrid();
        } else {
            initializeGrid();
        }
    }

    public void updateGrid() {
        if (simulator == null) {
            initializeGrid();
            return;
        }

        try {
            if (gridPane != null) {
                container.getChildren().remove(gridPane);
            }

            Grid mapGrid = simulator.getGrid();

            if (mapGrid == null) {
                throw new IllegalStateException("Map grid is null");
            }


            // Validate grid sizes
            if (mapGrid.getSizeX() <= 0 || mapGrid.getSizeY() <= 0) {
                throw new IllegalStateException("Invalid grid dimensions: " + mapGrid.getSizeX() + "x" + mapGrid.getSizeY());
            }


            double cellSize = defaultSize / Math.max(mapGrid.getSizeX(), mapGrid.getSizeY());
            gridPane = new GridPane();
            gridPane.setPrefSize(mapGrid.getSizeX() * cellSize, mapGrid.getSizeX() * cellSize);
            gridPane.setHgap(0);
            gridPane.setVgap(0);
            gridPane.setGridLinesVisible(true);

            // Create grid cells
            for (int y = 0; y < mapGrid.getSizeY(); y++) {
                for (int x = 0; x < mapGrid.getSizeX(); x++) {
                    Rectangle cell = new Rectangle(cellSize, cellSize);
                    cell.getStyleClass().add("grid-cell");
                    GridPane.setRowIndex(cell, y);
                    GridPane.setColumnIndex(cell, x);
                    gridPane.getChildren().add(cell);
                }
            }

            // Add elements
            for (int y = 0; y < mapGrid.getSizeY(); y++) {
                for (int x = 0; x < mapGrid.getSizeX(); x++) {
                    if (mapGrid != null) {
                        addElementToGrid(mapGrid.get(x,y), x, y, cellSize);
                    }
                }
            }

            container.getChildren().add(gridPane);
        } catch (IllegalStateException e) {
            initializeGrid();
            System.err.println("Error updating grid: " + e.getMessage());
        } catch (Exception e) {
            initializeGrid();
            System.err.println("Unexpected error updating grid: " + e.getMessage());
        }
    }

    private void addElementToGrid(Element element, int x, int y, double cellSize) {
        Text symbol = new Text();
        symbol.setStyle("-fx-font-size: " + (cellSize / 2) + ";");

        if (element instanceof City) {
            symbol.setText("🏠");
            symbol.getStyleClass().add("city-symbol");
        } else if (element instanceof Industry) {
            symbol.setText("🏭");
            symbol.getStyleClass().add("industry-symbol");
        } else if (element instanceof Station) {
            symbol.setText("🚂");
            symbol.getStyleClass().add("station-symbol");
            gridPane.getChildren().stream()
                    .filter(node -> node instanceof Rectangle &&
                            GridPane.getRowIndex(node) == y &&
                            GridPane.getColumnIndex(node) == x)
                    .findFirst()
                    .ifPresent(node -> node.getStyleClass().add("station-cell"));
        }

        GridPane.setRowIndex(symbol, y);
        GridPane.setColumnIndex(symbol, x);
        gridPane.getChildren().add(symbol);
    }
}