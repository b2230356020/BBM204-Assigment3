import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BioLeakContainment {

    public static List<Integer> dfsReachable(Digraph g, int source, String[] labels) {
        List<Integer> reachable = new ArrayList<>();
        boolean[] visited = new boolean[g.V()];

        dfs(g, source, visited, reachable);

        System.out.println("=== Part D, Task 1 " + labels[source] + "(" + source + ") ===");
        System.out.println("Stations at risk (" + reachable.size() + "):");
        for (int v : reachable) {
            System.out.println("  " + labels[v] + "(" + v + ")");
        }

        return reachable;
    }

    private static void dfs(Digraph g, int v, boolean[] visited, List<Integer> reachable) {
        visited[v] = true;
        reachable.add(v);

        for (int w : g.adj(v)) {
            if (!visited[w]) {
                dfs(g, w, visited, reachable);
            }
        }
    }

    public static List<List<Integer>> bfsLayers(Digraph g, int source, String[] labels) {
        int V = g.V();
        int[] distTo = new int[V];
        for (int i = 0; i < V; i++) distTo[i] = -1;

        Queue<Integer> queue = new LinkedList<>();

        distTo[source] = 0;
        queue.add(source);

        int maxDist = 0;

        while (!queue.isEmpty()) {
            int v = queue.poll();
            for (int w : g.adj(v)) {
                if (distTo[w] == -1) {
                    distTo[w] = distTo[v] + 1;
                    maxDist = Math.max(maxDist, distTo[w]);
                    queue.add(w);
                }
            }
        }

        List<List<Integer>> layers = new ArrayList<>();
        for (int i = 0; i <= maxDist; i++) {
            layers.add(new ArrayList<>());
        }

        for (int i = 0; i < V; i++) {
            if (distTo[i] != -1) {
                layers.get(distTo[i]).add(i);
            }
        }

        System.out.println("\n=== Part D, Task 2 " + labels[source] + "(" + source + ") ===");
        System.out.println("Evacuation priority layers:");

        for (int i = 0; i < layers.size(); i++) {
            List<Integer> layerNodes = layers.get(i);
            if (layerNodes.isEmpty()) continue;

            System.out.print("  Layer " + i);
            if (i == 0) {
                System.out.print(" (source)     : ");
            } else {
                System.out.print(" (priority " + i + "): ");
            }

            for (int j = 0; j < layerNodes.size(); j++) {
                int v = layerNodes.get(j);
                System.out.print(labels[v] + "(" + v + ")");
                if (j < layerNodes.size() - 1) System.out.print(", ");
            }
            System.out.println();
        }

        return layers;
    }
}