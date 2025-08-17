package pt.ipp.isep.dei.Sprint3.MDISC.US014;

import pt.ipp.isep.dei.Sprint3.MDISC.MainClasses.Simulator;
import pt.ipp.isep.dei.Sprint3.MDISC.MainClasses.Station;
import pt.ipp.isep.dei.Sprint3.MDISC.US013.Matrix;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Provides functionality for planning routes in a railway network.
 * This class includes methods for analyzing graph connectivity, finding Eulerian paths, and determining optimal starting stations.
 */
public class RoutePlanner {
    private final Matrix adjacencyMatrix;

    /**
     * Constructs a RoutePlanner with the given adjacency matrix.
     *
     * @param adjacencyMatrix the adjacency matrix representing the railway network
     * @throws IllegalArgumentException if adjacencyMatrix is null
     */
    public RoutePlanner(Matrix adjacencyMatrix) {
        this.adjacencyMatrix = adjacencyMatrix;
    }

    /**
     * Checks if the graph represented by the transitive closure matrix is fully connected.
     *
     * @param transitiveClosureMatrix the transitive closure matrix
     * @return true if the graph is fully connected, false otherwise
     */
    public static boolean isConnected(Matrix transitiveClosureMatrix) {
        int[][] closureMatrix = transitiveClosureMatrix.getMatrix();
        int size = closureMatrix.length;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (closureMatrix[i][j] == 0 && i != j) {
                    return false;
                }
            }
        }

        return true;
    }

    /**
     * Counts the number of vertices with odd degree in the adjacency matrix.
     *
     * @param adjacencyMatrix the adjacency matrix to analyze
     * @return count of vertices with odd degree
     * @throws IllegalArgumentException if matrix is null or empty
     */
    public static int getOddDegree(int[][] adjacencyMatrix) {
        if (adjacencyMatrix == null || adjacencyMatrix.length == 0) {
            throw new IllegalArgumentException("Adjacency matrix cannot be null or empty");
        }
        int oddDegreeCount = 0;
        int size = adjacencyMatrix.length;

        for (int i = 0; i < size; i++) {
            int degree = 0;
            for (int j = 0; j < size; j++) {
                if (adjacencyMatrix[i][j] > 0) {
                    degree++;
                }
            }
            if (degree % 2 != 0) {
                oddDegreeCount++;
            }
        }

        return oddDegreeCount;
    }

    /**
     * Finds possible starting stations for a semi-Eulerian path.
     *
     * @param simulator the railway network simulator
     * @param adjacencyMatrix the adjacency matrix of the network
     * @return list of station names that can start a semi-Eulerian path
     * @throws IllegalArgumentException if any parameter is null
     */
    public static List<String> findPossibleStartStationsSemiEulerian(Simulator simulator, int[][] adjacencyMatrix) {
        if (simulator == null || adjacencyMatrix == null) {
            throw new IllegalArgumentException("Parameters cannot be null");
        }
        List<String> possibleStations = new ArrayList<>();
        List<Station> stations = simulator.getStations();
        int[] indexes = simulator.getElectricLinesIndexes();

        for (int i = 0; i < adjacencyMatrix.length; i++) {
            int count = 0;
            for (int j = 0; j < adjacencyMatrix.length; j++) {
                if (adjacencyMatrix[i][j] == 1) {
                    count++;
                }
            }
            if (count % 2 != 0) {
                possibleStations.add(stations.get(indexes[i]).getName());
            }
        }

        return possibleStations;
    }

    /**
     * Finds an Eulerian path in the graph using Hierholzer's algorithm, selecting the starting vertex via getStartVertex.
     *
     * @param electricMatrix the adjacency matrix of electric lines
     * @param preferredStart the preferred starting vertex index
     * @return array of vertex indices representing the Eulerian path
     */
    public static int[] findEulerianPath(int[][] electricMatrix, int preferredStart) {
        int startIndex = getStartVertex(electricMatrix, preferredStart);
        if (startIndex == -1) {
            return new int[0];
        }

        int edgeCount = 0;
        for (int i = 0; i < electricMatrix.length; i++) {
            for (int j = i + 1; j < electricMatrix[i].length; j++) {
                if (electricMatrix[i][j] > 0) {
                    edgeCount++;
                }
            }
        }
        int maxPathSize = edgeCount + 1;

        int[][] matrixCopy = new int[electricMatrix.length][electricMatrix.length];
        for (int i = 0; i < electricMatrix.length; i++) {
            for (int j = 0; j < electricMatrix[i].length; j++) {
                matrixCopy[i][j] = electricMatrix[i][j];
            }
        }

        int[] path = new int[maxPathSize];
        int pathSize = 0;

        int[] currentPath = new int[electricMatrix.length];
        int currentPathSize = 0;
        currentPath[currentPathSize++] = startIndex;

        while (currentPathSize > 0) {
            int current = currentPath[currentPathSize - 1];
            boolean hasNeighbor = false;

            for (int i = 0; i < matrixCopy.length; i++) {
                if (matrixCopy[current][i] > 0) {
                    matrixCopy[current][i]--;
                    matrixCopy[i][current]--;
                    if (currentPathSize < currentPath.length) {
                        currentPath[currentPathSize++] = i;
                        hasNeighbor = true;
                        break;
                    }
                }
            }

            if (!hasNeighbor && pathSize < maxPathSize) {
                path[pathSize++] = current;
                currentPathSize--;
            }
        }

        int[] finalPath = new int[pathSize];
        for (int i = 0; i < pathSize; i++) {
            finalPath[i] = path[pathSize - 1 - i];
        }

        return finalPath;
    }

    /**
     * Calculates the degree of a vertex in the adjacency matrix.
     *
     * @param adjacencyMatrix the adjacency matrix
     * @param vertex the vertex index
     * @return degree of the vertex
     */
    private static int degree(int[][] adjacencyMatrix, int vertex) {
        int degree = 0;
        for (int i = 0; i < adjacencyMatrix[vertex].length; i++) {
            if (adjacencyMatrix[vertex][i] > 0) {
                degree++;
            }
        }
        return degree;
    }

    /**
     * Determines the optimal starting vertex for an Eulerian path.
     *
     * @param matrix the adjacency matrix
     * @param preferredStart the preferred starting vertex index
     * @return index of the optimal starting vertex, or -1 if none found
     */
    public static int getStartVertex(int[][] matrix, int preferredStart) {
        if (matrix == null || matrix.length == 0) {
            return -1;
        }
        int[] oddVertices = new int[matrix.length];
        int oddCount = 0;

        for (int i = 0; i < matrix.length; i++) {
            int deg = degree(matrix, i);
            if (deg % 2 != 0) {
                oddVertices[oddCount++] = i;
            }
        }

        if (oddCount == 0) {
            if (degree(matrix, preferredStart) > 0) {
                return preferredStart;
            }
            // Otherwise, find any vertex with degree > 0
            for (int i = 0; i < matrix.length; i++) {
                if (degree(matrix, i) > 0) {
                    return i;
                }
            }
        } else if (oddCount == 2) {
            // Graph is semi-Eulerian; prefer preferredStart if it's an odd vertex
            for (int i = 0; i < oddCount; i++) {
                if (oddVertices[i] == preferredStart) {
                    return preferredStart;
                }
            }
            return oddVertices[0];
        }

        return -1; // No Eulerian or semi-Eulerian path exists
    }

    /**
     * Gets all stations connected by electric lines.
     *
     * @param simulator the railway network simulator
     * @param adjacencyMatrix the adjacency matrix
     * @return list of station names
     */
    public static List<String> getPossibleStartStationsUsingElectricLines(Simulator simulator, int[][] adjacencyMatrix) {
        int[] electricStationIndexes = simulator.getElectricLinesIndexes();
        List<String> possibleStations = new ArrayList<>();
        List<Station> stations = simulator.getStations();

        for (int i = 0; i < electricStationIndexes.length; i++) {
            possibleStations.add(stations.get(electricStationIndexes[i]).getName());
        }
        return possibleStations;
    }

    /**
     * Reorganizes an Eulerian path to start at a specific station.
     *
     * @param eulerPath the original Eulerian path
     * @param startStationId the desired starting station ID
     * @return reorganized path
     * @throws IllegalArgumentException if path is null or start station not found
     */
    public static List<Integer> reorganizeEulerPath(List<Integer> eulerPath, int startStationId) {
        int startIndex = eulerPath.indexOf(startStationId);
        if (startIndex == -1) {
            throw new IllegalArgumentException("The Start Station ID was not found in the Euler Path!");
        }

        List<Integer> firstPart = eulerPath.subList(startIndex, eulerPath.size());
        List<Integer> secondPart = eulerPath.subList(0, startIndex);

        List<Integer> reorganizedPath = new ArrayList<>(firstPart);
        reorganizedPath.addAll(secondPart);
        reorganizedPath.add(startStationId);

        return reorganizedPath;
    }

    /**
     * Reverses an open Eulerian path.
     *
     * @param eulerPath the path to reverse
     * @return reversed path
     */
    public static List<Integer> reverseOpenEulerPath(List<Integer> eulerPath) {
        List<Integer> reversedPath = new ArrayList<>(eulerPath);
        Collections.reverse(reversedPath);
        return reversedPath;
    }
}