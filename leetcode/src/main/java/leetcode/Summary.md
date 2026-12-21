# 1. Array

## 1.1 Binary Search

int res = -1; int l = min, r = max;

while (l <= r) { int mid = (l + r) >>> 1; if (isValid (arr, mid)) { res = mid; r = mid - 1; } else { l = mid + 1; } }

## 1.2 Merge Interval

input: int[n][2] intervals

intervals.sort ((a, b) -> Integer.compare (a[0], b[0]));

List<int[]> merged = new ArrayList<>(); merged.add (arr[0]);

for (int i = 1; i < intervals.length; ++i) { int[] curInterval = intervals[i]; int[] lastInterval = merged.getLast ();

    if (lastInterval[1] >= curInterval[0]) {
        lastInterval[1] = Math.max(lastInterval[1], curInterval[1]);
    } else {
        merged.add(curInterval);
    }

}

## 1.3 Prefix Sum

input: int[n] arr

int[] prefixSum = new int[n + 1]; for (int i = 1; i < n; ++i) { prefixSum[i] = prefixSum[i - 1] + arr[i - 1]; }

=> sum[i : j] = prefixSum[i + 1] - prefixSum[j];

## 1.4 Difference Array

- update range query in O (1)

input: int[n] arr, queries[k][3] ~ [l, r, val]

int[] diff = new int[n + 1];

for (int i = 0; i < k; ++i) { int l, r, val = queries[i];

    diff[l] -= val;
    diff[r + 1] += val;

}

int curSum = 0; for (int i = 0; i < n; ++i) { curSum += diff[i]; nums[i] += curSum; }

## 1.5 Sliding Window

### 1.5.1 Fixed Length

### 1.5.2 Dynamic Length

## 1.6 Stack / Monotonic Arrays

## 1.7 Sliding Window + Deque

# 2. Backtracking

# 3. Bit

# 5. DP

# 6. Graph

## 6.1 BFS

## 6.2 DFS

## 6.3 Dijkstra

## 6.4 Union Find + Kruskal

## 6.5 Topological Sort

## 6.6 Binary Tree

```java
ReturnType dfs(TreeNode root, Parameters context) {
    // 1. Handle the empty subtree
    if (root == null) return baseValue;

    // 2. Handle locally decidable cases
    if (condition) return knownResult;

    // 3. Trust children to solve their subproblems
    ReturnType left = dfs(root.left, updatedContext);
    ReturnType right = dfs(root.right, updatedContext);

    // 4. Solve the current problem using their results
    return combine(root, left, right);
}
```

## 6.7 Trie

# 7. LinkedList

# 8. String

# 9. Design

## 9.1 HashMap

## 9.2 LRU Cache

## 9.3 Circular Queue

# 10. Other

## 10.1 Eratosthene

## 10.2 Power

