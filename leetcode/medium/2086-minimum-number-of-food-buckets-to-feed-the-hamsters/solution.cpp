class Solution {
public:
    int minimumBuckets(string hamsters) {
        int n = hamsters.length();
        int buckets = 0;
        int lastBucket = -2; // Tracks the index of the most recently placed bucket

        for (int i = 0; i < n; ++i) {
            if (hamsters[i] == 'H') {
                // 1. Check if already fed by a bucket immediately to its left
                if (lastBucket == i - 1) {
                    continue;
                }
                
                // 2. Greedily try placing a bucket to the right (can feed i + 2 as well)
                if (i + 1 < n && hamsters[i + 1] == '.') {
                    buckets++;
                    lastBucket = i + 1;
                } 
                // 3. Fallback: place a bucket to the left
                else if (i - 1 >= 0 && hamsters[i - 1] == '.') {
                    buckets++;
                    lastBucket = i - 1;
                } 
                // 4. Impossible to feed this hamster
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
};