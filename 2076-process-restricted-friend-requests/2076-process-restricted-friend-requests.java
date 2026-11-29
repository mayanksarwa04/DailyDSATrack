
class Solution {

    int[] parent;
    int[] size;

    // Find with path compression
    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    // Union by size
    public void union(int x, int y) {

        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) {
            return;
        }

        if (size[rootX] < size[rootY]) {
            parent[rootX] = rootY;
            size[rootY] += size[rootX];
        } else {
            parent[rootY] = rootX;
            size[rootX] += size[rootY];
        }
    }

    public boolean[] friendRequests(
        int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];
        size = new int[n];

        // Initially everyone belongs to their own component
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u);
            int rootV = find(v);

            // Already connected: request is successful
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean valid = true;

            // Check every restriction
            for (int[] restriction : restrictions) {

                int x = find(restriction[0]);
                int y = find(restriction[1]);

                // Would merging rootU and rootV
                // violate this restriction?
                if ((rootU == x && rootV == y) ||
                    (rootU == y && rootV == x)) {

                    valid = false;
                    break;
                }
            }

            if (valid) {
                union(rootU, rootV);
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }
}
