import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PowerGrid {

    public static boolean isConnected(Graph g) {
        if (g.V() == 0) return true;
        boolean[] visited = new boolean[g.V()];
        dfs(g, 0, visited);
        for (boolean v : visited) {
            if (!v) return false;
        }
        return true;
    }

    private static void dfs(Graph g, int v, boolean[] visited) {
        visited[v] = true;
        for (Edge e : g.adj(v)) {
            int w = e.other(v);
            if (!visited[w]) {
                dfs(g, w, visited);
            }
        }
    }

    public static List<Edge> kruskalMST(Graph g) {
        List<Edge> allEdges = new ArrayList<>();
        for (int v = 0; v < g.V(); v++) {
            for (Edge e : g.adj(v)) {
                if (e.either() == v) {
                    allEdges.add(e);
                }
            }
        }
        Collections.sort(allEdges);

        List<Edge> mst = new ArrayList<>();
        UnionFind uf = new UnionFind(g.V());

        for (Edge e : allEdges) {
            int v = e.either();
            int w = e.other(v);
            if (!uf.connected(v, w)) {
                uf.union(v, w);
                mst.add(e);
            }
        }
        return mst;
    }

    private static class UnionFind {
        private int[] parent;
        private int[] size;

        public UnionFind(int n) {
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        public int find(int p) {
            while (p != parent[p]) {
                parent[p] = parent[parent[p]];
                p = parent[p];
            }
            return p;
        }

        public void union(int p, int q) {
            int rootP = find(p);
            int rootQ = find(q);
            if (rootP == rootQ) return;
            if (size[rootP] < size[rootQ]) {
                parent[rootP] = rootQ;
                size[rootQ] += size[rootP];
            } else {
                parent[rootQ] = rootP;
                size[rootP] += size[rootQ];
            }
        }

        public boolean connected(int p, int q) {
            return find(p) == find(q);
        }
    }
}