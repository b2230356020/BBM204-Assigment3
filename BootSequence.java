import java.util.ArrayList;
import java.util.List;

public class BootSequence {

    private static boolean hasCycle;

    public static List<Integer> computeBootSequence(Digraph g, String[] labels) {
        int V = g.V();
        boolean[] visited = new boolean[V];
        boolean[] onStack = new boolean[V];
        List<Integer> postOrder = new ArrayList<>();

        hasCycle = false;

        for (int v = 0; v < V; v++) {
            if (!visited[v] && !hasCycle) {
                dfs(g, v, visited, onStack, postOrder, labels);
            }
        }

        if (hasCycle) {
            return null;
        }

        List<Integer> topologicalOrder = new ArrayList<>();
        for (int i = postOrder.size() - 1; i >= 0; i--) {
            topologicalOrder.add(postOrder.get(i));
        }

        return topologicalOrder;
    }

    private static void dfs(Digraph g, int v, boolean[] visited, boolean[] onStack, List<Integer> postOrder, String[] labels) {
        visited[v] = true;
        onStack[v] = true;

        for (int w : g.adj(v)) {
            if (hasCycle) return;

            if (!visited[w]) {
                dfs(g, w, visited, onStack, postOrder, labels);
            }
            else if (onStack[w]) {
                hasCycle = true;
                System.out.println("  [Cycle detected] Edge " + v + " → " + w + " creates a circular dependency.");
                return;
            }
        }

        onStack[v] = false;
        postOrder.add(v);
    }
}