import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CommHubs {

    public static void findHighInteractionZones(Digraph g, String[] labels) {
        int V = g.V();

        Digraph reversedGraph = g.reverse();
        boolean[] visited1 = new boolean[V];
        List<Integer> postOrder = new ArrayList<>();

        for (int v = 0; v < V; v++) {
            if (!visited1[v]) {
                dfsPostOrder(reversedGraph, v, visited1, postOrder);
            }
        }

        Collections.reverse(postOrder);

        boolean[] visited2 = new boolean[V];
        List<List<Integer>> sccs = new ArrayList<>();

        for (int v : postOrder) {
            if (!visited2[v]) {
                List<Integer> currentSCC = new ArrayList<>();
                dfsSCC(g, v, visited2, currentSCC);
                sccs.add(currentSCC);
            }
        }

        System.out.println("Total SCCs found: " + sccs.size());
        int highInteractionCount = 0;

        for (int i = 0; i < sccs.size(); i++) {
            List<Integer> scc = sccs.get(i);
            Collections.sort(scc);
            StringBuilder sb = new StringBuilder();
            sb.append("  SCC-").append(i);

            if (scc.size() > 1) {
                sb.append(" [HIGH-INTERACTION ZONE]: {");
                highInteractionCount++;
            } else {
                sb.append(": {");
            }

            for (int j = 0; j < scc.size(); j++) {
                sb.append(labels[scc.get(j)]);
                if (j < scc.size() - 1) {
                    sb.append(", ");
                }
            }
            sb.append("}");
            System.out.println(sb.toString());
        }

        System.out.println("High-Interaction Zones: " + highInteractionCount);
    }

    private static void dfsPostOrder(Digraph g, int v, boolean[] visited, List<Integer> postOrder) {
        visited[v] = true;
        for (int w : g.adj(v)) {
            if (!visited[w]) {
                dfsPostOrder(g, w, visited, postOrder);
            }
        }
        postOrder.add(v);
    }

    private static void dfsSCC(Digraph g, int v, boolean[] visited, List<Integer> component) {
        visited[v] = true;
        component.add(v);
        for (int w : g.adj(v)) {
            if (!visited[w]) {
                dfsSCC(g, w, visited, component);
            }
        }
    }
}
