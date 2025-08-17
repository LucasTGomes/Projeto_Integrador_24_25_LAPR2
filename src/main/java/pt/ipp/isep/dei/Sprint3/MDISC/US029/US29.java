package pt.ipp.isep.dei.Sprint3.MDISC.US029;

import pt.ipp.isep.dei.Sprint3.MDISC.CSVReader;
import pt.ipp.isep.dei.Sprint3.MDISC.MainClasses.Simulator;
import pt.ipp.isep.dei.Sprint3.MDISC.US014.RoutePlanner;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.Locale;
import java.util.Queue;

/**
 * Benchmarks US13 (connectivity via BFS-based transitive closure)
 * and US14 (Eulerian path) for scenarios 50–1500, writes CSVs.
 */
public class US29 {

    private static final String DATA_DIR     = "src/main/python/Sprint3/DataSet/";
    private static final String STATIONS_SUB = "Stations/";
    private static final String LINES_SUB    = "Lines/";
    private static final String OUT13        = "src/main/python/Sprint3/results/data_US13.csv";
    private static final String OUT14        = "src/main/python/Sprint3/results/data_US14.csv";
    private static final int    V            = 10;

    public static void main(String[] args) throws Exception {
        new File("src/main/python/Sprint3/results").mkdirs();

        try ( PrintWriter pw13 = new PrintWriter(new FileWriter(OUT13, false));
              PrintWriter pw14 = new PrintWriter(new FileWriter(OUT14, false)) ) {
            pw13.println("size,time");
            pw14.println("size,time");
        }

        for (int n = 50; n <= 1500; n += 50) {
            try {
                String sf = DATA_DIR + STATIONS_SUB + "Scenario_" + n + "_stations.csv";
                String lf = DATA_DIR + LINES_SUB    + "Scenario_" + n + "_lines.csv";

                Simulator sim = new Simulator();
                CSVReader reader = new CSVReader();
                reader.readStationsCSV(sim, sf);
                reader.readLinesCSV(sim, lf);

                int realN = sim.getStations().size();

                int[][] adj = sim.getAdjancencyMatrix(false).getMatrix();
                double avg13 = benchmarkBFSClosure(adj);
                appendLine(OUT13, realN, avg13);

                double avg14 = benchmarkEulerian(sim);
                appendLine(OUT14, realN, avg14);

                System.out.printf(
                        "scenario %d (realN=%d) → US13: %.3f ms, US14: %.3f ms%n",
                        n, realN, avg13, avg14
                );

            } catch (Exception e) {
                System.err.printf("Error at scenario %d: %s%n", n, e.getMessage());
            } finally {
                System.gc();
            }
        }

        System.out.println("US29 benchmark complete. CSVs written to:");
        System.out.println(" • " + OUT13);
        System.out.println(" • " + OUT14);
    }

    private static double benchmarkBFSClosure(int[][] adj) {
        int N = adj.length;
        long sum = 0;
        for (int rep = 0; rep < V; rep++) {
            long t0 = System.nanoTime();
            for (int src = 0; src < N; src++) {
                boolean[] visited = new boolean[N];
                Queue<Integer> q = new ArrayDeque<>();
                visited[src] = true;
                q.add(src);
                while (!q.isEmpty()) {
                    int u = q.poll();
                    for (int v = 0; v < N; v++) {
                        if (adj[u][v] == 1 && !visited[v]) {
                            visited[v] = true;
                            q.add(v);
                        }
                    }
                }
            }
            sum += (System.nanoTime() - t0);
        }
        return (sum / (double) V) / 1e6;
    }

    private static double benchmarkEulerian(Simulator sim) {
        long sum = 0;
        for (int rep = 0; rep < V; rep++) {
            long t0 = System.nanoTime();
            int[][] base = sim.getAdjancencyMatrix(false).getMatrix();
            RoutePlanner.findEulerianPath(base, 0);
            sum += (System.nanoTime() - t0);
        }
        return (sum / (double) V) / 1e6;
    }

    private static void appendLine(String path, int size, double timeMs) throws Exception {
        try (PrintWriter pw = new PrintWriter(new FileWriter(path, true))) {
            pw.printf(Locale.US, "%d,%.6f%n", size, timeMs);
        }
    }
}
