class UnionFind {

    private final int[] parent;
    private final int[] rank;
    private final int[] size;

    UnionFind(int n) {

        parent = new int[n];
        rank = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
            size[i] = 1;
        }
    }

    // Find with path compression
    int find(int x) {

        if (x < 0 || x >= parent.length) {
            throw new IllegalArgumentException("Invalid node: " + x);
        }

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    // Union by rank
    void union(int x, int y) {

        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) {
            return;
        }

        if (rank[rootX] < rank[rootY]) {

            parent[rootX] = rootY;
            size[rootY] += size[rootX];

        } else if (rank[rootX] > rank[rootY]) {

            parent[rootY] = rootX;
            size[rootX] += size[rootY];

        } else {

            parent[rootY] = rootX;
            rank[rootX]++;
            size[rootX] += size[rootY];
        }
    }

    // Count connected components
    int countComponents() {

        int count = 0;

        for (int i = 0; i < parent.length; i++) {

            if (find(i) == i) {
                count++;
            }
        }

        return count;
    }

    // Find largest component size
    int largestComponentSize() {

        int maxSize = 0;

        for (int i = 0; i < parent.length; i++) {

            if (find(i) == i && size[i] > maxSize) {
                maxSize = size[i];
            }
        }

        return maxSize;
    }
}

public class union {

    public static void main(String[] args) {

        int channels = 12000;

        UnionFind uf = new UnionFind(channels);

        // Sample channel-membership edges
        int[][] edges = {
            {0, 1},
            {1, 2},
            {2, 3},
            {4, 5},
            {5, 6},
            {7, 8},
            {8, 9},
            {9, 10},
            {10, 11}
        };

        int findOperations = 0;

        // Process all edges
        for (int[] edge : edges) {

            uf.union(edge[0], edge[1]);

            // Each union performs 2 find() operations
            findOperations += 2;
        }

        int components = uf.countComponents();
        int largestSize = uf.largestComponentSize();

        System.out.println("Slack Channel Membership Graph");
        System.out.println("--------------------------------");

        System.out.println("Total Channels: " + channels);
        System.out.println("Total Membership Edges Processed: " + edges.length);

        System.out.println("\nConnected Components: " + components);
        System.out.println("Largest Component Size: " + largestSize);
        System.out.println("\nTotal find() Operations: " + findOperations);

        System.out.println("Approximate Complexity: O(E alpha(V))");

        System.out.println("\nTime Complexity:");
        System.out.println("Union-Find Processing = O(E alpha(V))");
        System.out.println("Connected Component Extraction = O(V alpha(V))");
        System.out.println("Largest Component Size Extraction = O(V)");

        System.out.println("\nPath compression and union-by-rank");
        System.out.println("help reduce pointer hops significantly.");
    }
}
