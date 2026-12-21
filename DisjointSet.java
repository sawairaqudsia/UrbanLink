public class DisjointSet {

    private int[] parent;
    private int[] rank;

    public DisjointSet(int size) {

        parent = new int[size];
        rank = new int[size];

        for (int i = 0; i < size; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }

    // Find the parent of a node
    public int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    // Combine two sets
    public boolean union(int x, int y) {

        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) {
            return false;
        }

        // Union by rank
        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        }

        else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        }

        else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }

        return true;
    }
}