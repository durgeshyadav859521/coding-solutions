class Solution {
  public:
    bool isSafe(int node, int c, vector<int>& color, vector<vector<int>>& adj) {
        for (int neighbor : adj[node]) {
            if (color[neighbor] == c) {
                return false;
            }
        }
        return true;
    }

    bool solve(int node, int V, int m, vector<int>& color, vector<vector<int>>& adj) {
        if (node == V) {
            return true;
        }
        for (int c = 1; c <= m; c++) {
            if (isSafe(node, c, color, adj)) {
                color[node] = c; 

                if (solve(node + 1, V, m, color, adj)) {
                    return true;
                }

                color[node] = 0; 
            }
        }

        return false;
    }

    bool graphColoring(vector<vector<int>>& adj, int m) {
        int V = adj.size();
        vector<int> color(V, 0); 

        return solve(0, V, m, color, adj);
    }
};