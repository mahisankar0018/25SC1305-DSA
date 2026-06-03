import java.util.*;

class Edge {
    int to, weight;

    Edge(int to, int weight) {
        this.to = to;
        this.weight = weight;
    }
}

public class IRCTCAStarSearch {

    /** A* search. Returns shortest distance from source to target. -1 if unreachable.
     *  heuristic[v] must be admissible: h(v) ≤ true remaining cost from v to target. */
    static int aStar(int n, List<List<Edge>> adj, int source, int target, int[] heuristic) {
        int[] g = new int[n];
        Arrays.fill(g, Integer.MAX_VALUE);
        g[source] = 0;

        PriorityQueue<int[]> pq =
                new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        pq.offer(new int[]{heuristic[source], source});

        while (!pq.isEmpty()) {
            int[] top = pq.poll();
            int f = top[0];
            int u = top[1];

            if (u == target)
                return g[u];

            // TODO 1: stale-skip
            if (f > g[u] + heuristic[u])
                continue;

            // TODO 2: relax neighbours
            for (Edge e : adj.get(u)) {
                int newG = g[u] + e.weight;

                if (newG < g[e.to]) {
                    g[e.to] = newG;
                    pq.offer(new int[]{newG + heuristic[e.to], e.to});
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int n = 8;

        int MUM = 0;
        int NGP = 1;
        int HYD = 2;
        int PAT = 3;
        int BBS = 4;
        int RNC = 5;
        int VSK = 6;
        int KOL = 7;

        List<List<Edge>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        addEdge(adj, MUM, NGP, 400);
        addEdge(adj, MUM, HYD, 500);
        addEdge(adj, NGP, PAT, 350);
        addEdge(adj, HYD, VSK, 300);
        addEdge(adj, PAT, KOL, 300);
        addEdge(adj, VSK, BBS, 250);
        addEdge(adj, BBS, KOL, 200);
        addEdge(adj, PAT, RNC, 250);
        addEdge(adj, RNC, KOL, 350);
        addEdge(adj, VSK, RNC, 400);

        int[] heuristic = {
                900, 600, 750, 400, 300, 350, 550, 0
        };

        int shortestFare = aStar(n, adj, MUM, KOL, heuristic);

        System.out.println("IRCTC Fare Routing using A* Search");
        System.out.println("----------------------------------");
        System.out.println("Source: Mumbai");
        System.out.println("Destination: Kolkata");
        System.out.println("Shortest Fare: ₹" + shortestFare);

        System.out.println("\nTime Complexity:");
        System.out.println("Worst Case: O((V + E) log V)");

        System.out.println("\nHeuristic Conditions:");
        System.out.println("Admissibility: h(v) <= true remaining cost");
        System.out.println("Consistency: h(u) <= w(u,v) + h(v)");
    }

    static void addEdge(List<List<Edge>> adj, int u, int v, int w) {
        adj.get(u).add(new Edge(v, w));
        adj.get(v).add(new Edge(u, w));
    }
}