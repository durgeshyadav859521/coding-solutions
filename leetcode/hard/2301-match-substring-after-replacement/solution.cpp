class Solution {
public:
    bool matchReplacement(string s, string sub, vector<vector<char>>& mappings) {
        bool canMap[128][128] = {false};
        for (int i = 0; i < 128; ++i) {
            canMap[i][i] = true;
        }
        for (const auto& pair : mappings) {
            canMap[pair[0]][pair[1]] = true;
        }
        int n = s.length();
        int m = sub.length();
        for (int i = 0; i <= n - m; ++i) {
            bool match = true;
            for (int j = 0; j < m; ++j) {
                if (!canMap[sub[j]][s[i + j]]) {
                    match = false;
                    break;
                }
            }
            if (match) {
                return true;
            }
        }
        return false;
    }
};


        

