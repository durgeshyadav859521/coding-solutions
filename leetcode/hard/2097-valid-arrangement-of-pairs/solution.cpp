class Solution {
public:
    vector<vector<int>> validArrangement(vector<vector<int>>& pairs) {
        unordered_map<int, vector<int>> adj;
        unordered_map<int, int> outDeg, inDeg;
        for (const auto& p : pairs) {
            adj[p[0]].push_back(p[1]);
            outDeg[p[0]]++;
            inDeg[p[1]]++;
        }
        int startNode = pairs[0][0];
        for (const auto& [node, deg] : outDeg) {
            if (deg - inDeg[node] == 1) {
                startNode = node;
                break;
            }
        }
        vector<int> path, st = {startNode};
        while (!st.empty()) {
            int curr = st.back();
            if (!adj[curr].empty()) {
                int nextNode = adj[curr].back();
                adj[curr].pop_back();
                st.push_back(nextNode);
            } else {
                path.push_back(curr);
                st.pop_back();
            }
        }
        reverse(path.begin(), path.end());
        vector<vector<int>> result;
        result.reserve(pairs.size());
        for (size_t i = 0; i + 1 < path.size(); ++i) {
            result.push_back({path[i], path[i + 1]});
        }
        return result;
    }
};