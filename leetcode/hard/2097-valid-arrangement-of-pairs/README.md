# Valid Arrangement of Pairs

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

You are given a  **0-indexed**  2D integer array `pairs` where `pairs[i] = [starti, endi]`. An arrangement of `pairs` is  **valid**  if for every index `i` where `1 <= i < pairs.length`, we have `endi-1 == starti`.

Return  ***any**  valid arrangement of *`pairs`.

 **Note:**  The inputs will be generated such that there exists a valid arrangement of `pairs`.

 

Original
C++
 **Example 1:** 

```
Input: pairs = [[5,1],[4,5],[11,9],[9,4]]
Output: [[11,9],[9,4],[4,5],[5,1]]
Explanation:
This is a valid arrangement since endi-1 always equals starti.
end0 = 9 == 9 = start1 
end1 = 4 == 4 = start2
end2 = 5 == 5 = start3

```

 **Example 2:** 

```
Input: pairs = [[1,3],[3,2],[2,1]]
Output: [[1,3],[3,2],[2,1]]
Explanation:
This is a valid arrangement since endi-1 always equals starti.
end0 = 3 == 3 = start1
end1 = 2 == 2 = start2
The arrangements [[2,1],[1,3],[3,2]] and [[3,2],[2,1],[1,3]] are also valid.

```

 **Example 3:** 

```
Input: pairs = [[1,2],[1,3],[2,1]]
Output: [[1,2],[2,1],[1,3]]
Explanation:
This is a valid arrangement since endi-1 always equals starti.
end0 = 2 == 2 = start1
end1 = 1 == 1 = start2

```

 

 **Constraints:** 

- 1 <= pairs.length <= 105
- pairs[i].length == 2
- 0 <= starti, endi <= 109
- starti != endi
- No two pairs are exactly the same.
- There exists a valid arrangement of pairs.

## Solution

**Language:** C++  
**Runtime:** 452 ms (beats 59.42%)  
**Memory:** 314.3 MB (beats 83.51%)  
**Submitted:** 2026-12-06T19:24:14.394Z  

```cpp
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
```

---

[View on LeetCode](https://leetcode.com/problems/valid-arrangement-of-pairs/)