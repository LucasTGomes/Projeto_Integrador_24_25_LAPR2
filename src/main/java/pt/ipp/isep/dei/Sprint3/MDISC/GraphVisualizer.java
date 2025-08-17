package pt.ipp.isep.dei.Sprint3.MDISC;

import pt.ipp.isep.dei.Sprint3.MDISC.MainClasses.RailwayLine;
import pt.ipp.isep.dei.Sprint3.MDISC.MainClasses.Simulator;
import pt.ipp.isep.dei.Sprint3.MDISC.MainClasses.Station;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.List;

/**
 * This class visualizes a centralized railway network graph with stations and railway lines.
 * Stations are shown with distinct colors based on their type, and the Eulerian path can be highlighted.
 */
public class GraphVisualizer extends JPanel {

    private final Simulator network;
    private final Map<String, Point> stationPositions;
    private final Map<String, String> stationTypes;

    private List<Integer> shortestPath;

    public GraphVisualizer(Simulator network) {
        this.network = network;
        this.stationPositions = new HashMap<>();
        this.stationTypes = new HashMap<>();
        this.setPreferredSize(new Dimension(900, 700));
        processStationTypes(); // Identify station types (e.g., Terminal, Depot)
        generateCentralizedStationPositions(); // Generate random positions for stations
    }

    public void setHighlightedPath(List<Integer> path) {
        this.shortestPath = path;
    }

    private void processStationTypes() {
        for (Station station : network.getStations()) {
            if (station.isTerminal()) {
                stationTypes.put(station.getName(), "Terminal");
            } else if (station.isDepot()) {
                stationTypes.put(station.getName(), "Depot");
            } else {
                stationTypes.put(station.getName(), "Station");
            }
        }
    }

    private void generateCentralizedStationPositions() {
        int panelWidth = this.getPreferredSize().width;
        int panelHeight = this.getPreferredSize().height;
        int margin = 50;
        Random random = new Random();

        for (Station station : network.getStations()) {
            int x = margin + random.nextInt(panelWidth - 2 * margin);
            int y = margin + random.nextInt(panelHeight - 2 * margin);
            stationPositions.put(station.getName(), new Point(x, y));
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.setFont(new Font("Arial", Font.BOLD, 22));
        g2d.setColor(Color.BLACK);
        g2d.drawString("Railway Network Visualization", getWidth() / 2 - 140, 30);

        // Draw railway lines
        for (RailwayLine line : network.getRailwayLines()) {
            Point from = stationPositions.get(line.getFromStation().getName());
            Point to = stationPositions.get(line.getToStation().getName());

            if (from != null && to != null) {
                g2d.setColor(line.isElectrified() ? Color.BLUE : Color.GRAY);
                g2d.setStroke(new BasicStroke(3));
                g2d.drawLine(from.x, from.y, to.x, to.y);
            }
        }

        // Shortest path
        if (shortestPath != null && shortestPath.size() > 1) {
            g2d.setColor(Color.MAGENTA);
            g2d.setStroke(new BasicStroke(4));
            for (int i = 0; i < shortestPath.size() - 1; i++) {
                Point p1 = stationPositions.get(network.getStations().get(shortestPath.get(i)).getName());
                Point p2 = stationPositions.get(network.getStations().get(shortestPath.get(i + 1)).getName());
                g2d.drawLine(p1.x, p1.y, p2.x, p2.y);
            }
        }

        // Draw stations
        for (Map.Entry<String, Point> entry : stationPositions.entrySet()) {
            String stationName = entry.getKey();
            Point position = entry.getValue();

            String stationType = stationTypes.get(stationName);
            Color nodeColor;
            if ("Terminal".equals(stationType)) {
                nodeColor = Color.RED;
            } else if ("Depot".equals(stationType)) {
                nodeColor = Color.YELLOW;
            } else {
                nodeColor = Color.GREEN;
            }

            int nodeDiameter = 12;
            g2d.setColor(nodeColor);
            g2d.fillOval(position.x - nodeDiameter / 2, position.y - nodeDiameter / 2, nodeDiameter, nodeDiameter);

            g2d.setColor(Color.BLACK);
            g2d.drawOval(position.x - nodeDiameter / 2, position.y - nodeDiameter / 2, nodeDiameter, nodeDiameter);

            g2d.setFont(new Font("Arial", Font.PLAIN, 12));
            g2d.drawString(stationName, position.x - g2d.getFontMetrics().stringWidth(stationName) / 2, position.y - 15);
        }

        drawLegend(g2d);
    }

    private void drawLegend(Graphics2D g2d) {
        int legendX = getWidth() - 220;
        int legendY = getHeight() - 160;
        int legendWidth = 200;
        int legendHeight = 160;

        g2d.setColor(Color.WHITE);
        g2d.fillRect(legendX, legendY, legendWidth, legendHeight);
        g2d.setColor(Color.BLACK);
        g2d.drawRect(legendX, legendY, legendWidth, legendHeight);

        g2d.setFont(new Font("Arial", Font.BOLD, 16));
        g2d.drawString("Legend:", legendX + 10, legendY + 20);

        g2d.setFont(new Font("Arial", Font.PLAIN, 14));
        g2d.setColor(Color.RED);
        g2d.fillOval(legendX + 10, legendY + 30, 12, 12);
        g2d.setColor(Color.BLACK);
        g2d.drawString("Terminal", legendX + 30, legendY + 40);

        g2d.setColor(Color.GREEN);
        g2d.fillOval(legendX + 10, legendY + 50, 12, 12);
        g2d.setColor(Color.BLACK);
        g2d.drawString("Station", legendX + 30, legendY + 60);

        g2d.setColor(Color.YELLOW);
        g2d.fillOval(legendX + 10, legendY + 70, 12, 12);
        g2d.setColor(Color.BLACK);
        g2d.drawString("Depot", legendX + 30, legendY + 80);

        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        g2d.drawString("Lines:", legendX + 10, legendY + 100);

        g2d.setColor(Color.BLUE);
        g2d.setStroke(new BasicStroke(3));
        g2d.drawLine(legendX + 10, legendY + 110, legendX + 50, legendY + 110);
        g2d.setColor(Color.BLACK);
        g2d.drawString("Electrified", legendX + 60, legendY + 115);

        g2d.setColor(Color.GRAY);
        g2d.setStroke(new BasicStroke(3));
        g2d.drawLine(legendX + 10, legendY + 130, legendX + 50, legendY + 130);
        g2d.setColor(Color.BLACK);
        g2d.drawString("Non-electrified", legendX + 60, legendY + 135);

        g2d.setColor(Color.MAGENTA);
        g2d.setStroke(new BasicStroke(4));
        g2d.drawLine(legendX + 10, legendY + 150, legendX + 50, legendY + 150);
        g2d.setColor(Color.BLACK);
        g2d.drawString("Shortest path", legendX + 60, legendY + 155);
    }

    public static void visualize(Simulator network) {
        visualize(network, null);
    }

    public static void visualize(Simulator network, List<Integer> highlightedPath) {
        JFrame frame = new JFrame("Railway Network Visualization");
        GraphVisualizer visualizer = new GraphVisualizer(network);
        visualizer.setHighlightedPath(highlightedPath);

        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.add(visualizer);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}