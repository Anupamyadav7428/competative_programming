import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import java.util.List;
import java.util.Arrays;

class D_Cycle_in_Graph {
    // Global variables for graph state
    static int n; // number of nodes
    static int m; // number of edges
    static int k; // lower limit on degree
    static List<Integer>[] adj; // Adjacency list
    static boolean[] vis; // Visited array
    static int[] parent; // Parent in DFS tree
    static int[] depth; // Depth in DFS tree (distance from root)

    /**
     * Reconstructs and prints the cycle formed by the back-edge (u, v).
     */
    public static void printCycle(int u, int v) {
        // u is the current node, v is the back-edge target (ancestor)
        List<Integer> arr = new ArrayList<>();
        int curr = u;
        
        // Traverse up the parent pointers from u to v (inclusive)
        while (curr != v) {
            arr.add(curr);
            curr = parent[curr];
        }
        arr.add(v); // Add the ancestor node v to close the path
        
        // Reverse it to get the cycle in a standard traversal order (e.g., v -> ... -> u)
        Collections.reverse(arr); 

        // 1. Print the length of the cycle
        System.out.println(arr.size());

        // 2. Print the cycle nodes separated by spaces using StringBuilder
        StringBuilder sb = new StringBuilder();
        for (int node : arr) {
            sb.append(node).append(" ");
        }

        // Remove the trailing space that the loop adds
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }

        System.out.println(sb.toString());
        
        // Terminate the program immediately upon finding a valid cycle
        System.exit(0);
    }

    /**
     * DFS function to traverse the graph and detect long back-edges.
     */
    public static void dfs(int node) {
        vis[node] = true;
        
        // Sorting neighbors ensures deterministic traversal, which helps ensure
        // the same long cycle is found consistently across test environments.
        Collections.sort(adj[node]);

        for (int neighbor : adj[node]) {
            // 1. Skip the edge that leads back to the immediate parent in the DFS tree
            if (neighbor == parent[node]) {
                continue;
            }

            if (!vis[neighbor]) {
                // 2. Forward edge to an unvisited node
                parent[neighbor] = node;
                depth[neighbor] = depth[node] + 1;
                dfs(neighbor);
            } else {
                // 3. Back-edge detected (neighbor is an ancestor of node)
                
                // Cycle length = depth[node] - depth[neighbor] + 1
                int cycleLength = depth[node] - depth[neighbor] + 1;
                
                // Check if the cycle is long enough (length >= k + 1)
                if (cycleLength >= k + 1) {
                    printCycle(node, neighbor);
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Read n, m, k (Standard guaranteed input format)
        n = sc.nextInt();
        m = sc.nextInt();
        k = sc.nextInt();

        // Initialize adjacency list (1-indexed)
        adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
        }

        // Read edges and build graph (undirected)
        for (int i = 0; i < m; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            adj[a].add(b);
            adj[b].add(a);
        }
        sc.close();

        // Initialize auxiliary arrays (1-indexed)
        vis = new boolean[n + 1];
        parent = new int[n + 1];
        depth = new int[n + 1];

        // Use -1 as the sentinel value for 'no parent' to avoid conflict with valid nodes (1..n)
        Arrays.fill(parent, -1);

        // Start DFS from any unvisited node (handles disconnected components)
        for (int i = 1; i <= n; i++) {
            if (!vis[i]) {
                parent[i] = -1; // Root node has no parent
                depth[i] = 0;
                dfs(i);
            }
        }
    }
}