class Vertex {
    int id;
    int d;  // distance from source
    Vertex parent;
    boolean visited;
    
    public Vertex(int id) {
        this.id = id;
        this.d = Integer.MAX_VALUE;
        this.parent = null;
        this.visited = false;
    }
}

public class Graph {
    public static void main(String[] args) {
        int[][] w = weights("dijkstra2.txt");
        Vertex[] G = new Vertex[w.length];
        // You can switch between algorithms by commenting/uncommenting:
        dijkstra(G, w, 0);
        // bellmanFord(G, w, 0);
        
        // Print results in format: "a: 0 via a"
        for (int i = 0; i < G.length; i++) {
            char vertexName = (char)('a' + i);
            char parentName = G[i].parent == null ? vertexName : (char)('a' + G[i].parent.id);
            System.out.println(vertexName + ": " + G[i].d + " via " + parentName);
        }
    }

    // Bellman-Ford algorithm: handles negative weights (no negative cycles)
    public static void bellmanFord(Vertex[] G, int[][] w, int si) {
        initializeSingleSource(G, si);

        int n = G.length;
        // Relax all edges |V|-1 times
        for (int k = 0; k < n - 1; k++) {
            for (int u = 0; u < n; u++) {
                for (int v = 0; v < n; v++) {
                    if (w[u][v] != 0 && G[u].d != Integer.MAX_VALUE) {
                        int weight = w[u][v];
                        if (G[v].d > G[u].d + weight) {
                            G[v].d = G[u].d + weight;
                            G[v].parent = G[u];
                        }
                    }
                }
            }
        }
    }

    public static void dijkstra(Vertex[] G, int[][] w, int si) {
        initializeSingleSource(G, si);
        Vertex u;
        while ((u = dequeue(G)) != null) {
            u.visited = true;
            for (int j = 0; j < w[u.id].length; j++) {
                if (w[u.id][j] != 0) {  // if there's an edge
                    relax(u, G[j], w);
                }
            }
        }
    }

    public static void relax(Vertex u, Vertex v, int[][] w) {
        int weight = w[u.id][v.id];
        if (v.d > u.d + weight) {
            v.d = u.d + weight;
            v.parent = u;
        }
    }

    public static Vertex dequeue(Vertex[] G) {
        Vertex ret = null; 
        for (Vertex v : G) {
            if (v.visited)
                continue;
            else if (ret == null || ret.d > v.d) 
                ret = v;
        }
        return ret;
    }

    public static void initializeSingleSource(Vertex[] G, int si) {
        for (int i = 0; i < G.length; i++) {
            G[i] = new Vertex(i);
        }
        G[si].d = 0;
    }

    public static int[][] weights(String path) {
        String contents = Frequency.read(path);
        String[] rows = contents.split("\n");
        int[][] ret = new int[rows.length][rows[0].split(",").length];
        String[] row = null;
        for (int i = 0; i < ret.length; i++) {
            row = rows[i].split(",");
            for (int j = 0; j < ret[i].length; j++) 
                ret[i][j] = Integer.parseInt(row[j]);
        }
        return ret;
    }
}
