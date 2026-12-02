class Solution {
public:
    int longestBalanced(string s) {
        int n = s.size();
        int answer = 0;
        for (int i = 0; i < n; i++) {
            int freq[26] = {0};
            int distinct = 0;
            int maxFreq = 0;
            for (int j = i; j < n; j++) {
                int index = s[j] - 'a';
                if (freq[index] == 0) {
                    distinct++;
                }
                freq[index]++;
                maxFreq = max(maxFreq, freq[index]);
                int length = j - i + 1;
                if (maxFreq * distinct == length) {
                    answer = max(answer, length);
                }
            }
        }
        return answer;
    }
};