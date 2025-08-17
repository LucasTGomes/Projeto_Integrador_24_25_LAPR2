package pt.ipp.isep.dei.Sprint3.MDISC.US027;

import pt.ipp.isep.dei.Sprint3.MDISC.MainClasses.Simulator;

/**
 * Implements Dijkstra's algorithm for finding the shortest path in a weighted graph.
 * All weights are assumed to be non-negative.
 */
public class DijkstraAlgorithm {

    /**
     * Computes the shortest distances from the source node to all other nodes in the graph
     * using Dijkstra's algorithm.
     *
     * @param graph The adjacency matrix representing the graph. graph[i][j] holds the weight between nodes i and j.
     *              If there is no connection, it should be set to Double.POSITIVE_INFINITY.
     * @param source The index of the starting node.
     * @param prev   An array to store the predecessor of each node in the shortest path.
     * @return An array containing the shortest distances from the source to each node.
     */
    public static double[] dijkstra(double[][] graph, int source, int[] prev) {
        int n = graph.length;
        double[] dist = new double[n];
        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            dist[i] = Double.POSITIVE_INFINITY;
        }

        for (int i = 0; i < n; i++) {
            prev[i] = -1;
        }

        dist[source] = 0;

        for (int count = 0; count < n - 1; count++) {
            int u = getMinDistanceNode(dist, visited);
            if (u == -1) {
                break;
            }

            visited[u] = true;

            for (int v = 0; v < n; v++) {
                if (!visited[v] && graph[u][v] != Double.POSITIVE_INFINITY && dist[u] + graph[u][v] < dist[v]) {
                    dist[v] = dist[u] + graph[u][v];
                    prev[v] = u;
                }
            }
        }

        return dist;
    }

    /**
     * Retrieves the index of the node with the minimum distance that has not yet been visited.
     *
     * @param dist    The array of distances from the source node.
     * @param visited The array indicating whether a node has already been visited.
     * @return The index of the node with the minimum distance.
     */
    private static int getMinDistanceNode(double[] dist, boolean[] visited) {
        double min = Double.POSITIVE_INFINITY;
        int minIndex = -1;

        for (int v = 0; v < dist.length; v++) {
            if (!visited[v] && dist[v] < min) {
                min = dist[v];
                minIndex = v;
            }
        }

        return minIndex;
    }

    /**
     * Reconstructs the shortest path from the source to the target using the predecessor array.
     *
     * @param prev   The array containing the predecessor of each node.
     * @param target The destination node index.
     * @return An array of node indices representing the path from source to target.
     */
    public static int[] getPath(int[] prev, int target) {
        int size = 0;
        for (int i = target; i != -1; i = prev[i]) {
            size++;
        }
        int[] path = new int[size];
        int index = size - 1;
        for (int i = target; i != -1; i = prev[i]) {
            path[index--] = i;
        }
        return path;
    }

    /**
     * Calculates the total distance of a path by summing the weights of consecutive edges.
     *
     * @param graph The adjacency matrix representing the graph.
     * @param path  An array of node indices representing the path.
     * @return The total distance of the path.
     */
    public static double calculatePathDistance(double[][] graph, int[] path) {
        double totalDistance = 0.0;
        for (int i = 0; i < path.length - 1; i++) {
            int from = path[i];
            int to = path[i + 1];
            totalDistance += graph[from][to];
        }
        return totalDistance;
    }

    /**
     * Computes the shortest path through all specified stop stations in order.
     *
     * @param graph      The adjacency matrix representing the graph.
     * @param simulator  The simulator containing station data.
     * @param stopIndices Array of indices representing the stop stations to visit in order.
     * @return Array of node indices representing the full shortest path through all stop stations, or null if no path exists.
     */
    public static int[] computeShortestPathThroughStops(double[][] graph, Simulator simulator, int[] stopIndices) {
        int maxPossibleSize = graph.length * stopIndices.length;
        int[] tempPath = new int[maxPossibleSize];
        int pathSize = 0;

        for (int i = 0; i < stopIndices.length - 1; i++) {
            int source = stopIndices[i];
            int target = stopIndices[i + 1];
            int[] prev = new int[graph.length];
            double[] dist = dijkstra(graph, source, prev);

            if (dist[target] == Double.POSITIVE_INFINITY) {
                System.out.println("\nNo path found between stop stations: " +
                        simulator.getStations().get(source).getName() + " -> " +
                        simulator.getStations().get(target).getName());
                return null;
            }

            int[] segmentPath = getPath(prev, target);
            int startIndex = (i > 0) ? 1 : 0;
            for (int j = startIndex; j < segmentPath.length; j++) {
                if (pathSize >= maxPossibleSize) {
                    return null;
                }
                tempPath[pathSize++] = segmentPath[j];
            }
        }

        int[] finalPath = new int[pathSize];
        for (int i = 0; i < pathSize; i++) {
            finalPath[i] = tempPath[i];
        }
        return finalPath;
    }
}