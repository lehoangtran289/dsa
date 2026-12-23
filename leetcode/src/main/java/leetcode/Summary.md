# 1. Array

## 1.1 Binary Search

```java
public int binarySearch(int[] arr) {
    int res = -1;
    int l = min, r = max;

    while (l <= r) {
        int mid = (l + r) >>> 1;
        
        if (isValid(arr, mid)) {
            res = mid;
            r = mid - 1;
        } else {
            l = mid + 1;
        }
    }
    return res;
}
```

## 1.2 Merge Interval

```java
public List<int[]> mergeIntervals(int[][] intervals) {
    // Guard against empty input
    if (intervals == null || intervals.length == 0) {
        return new ArrayList<>();
    }

    // 1. Sort intervals by start time in ascending order
    intervals.sort((a, b) -> Integer.compare(a[0], b[0]));

    List<int[]> merged = new ArrayList<>();
    merged.add(arr[0]);

    // 2. Iterate through remaining intervals and merge overlaps
    for (int i = 1; i < intervals.length; ++i) {
        int[] curInterval = intervals[i];
        int[] lastInterval = merged.getLast();

        // Overlap check
        if (lastInterval[1] >= curInterval[0]) {
            lastInterval[1] = Math.max(lastInterval[1], curInterval[1]);
        } else {
            merged.add(curInterval);
        }
    }
}
```

## 1.3 Prefix Sum

```java
// 1. Build 1-indexed prefix sum array in O(n) time
// prefixSum[k] stores the sum of arr[0 ... k - 1], with prefixSum[0] = 0
public int[] buildPrefixSum(int[] arr) {
    int n = arr.length;
    int[] prefixSum = new int[n + 1];

    for (int i = 1; i <= n; ++i) {
        prefixSum[i] = prefixSum[i - 1] + arr[i - 1];
    }
    return prefixSum;
}

// 2. Query inclusive range sum arr[i ... j]
public long rangeSum(long[] prefixSum, int i, int j) {
    return prefixSum[j + 1] - prefixSum[i];
}

```

## 1.4 Difference Array

- Goal: Update range query in O (1)

```java
// query = [l, r, val]
public int[] applyRangeUpdates(int[] arr, int[][] queries) {
    int n = arr.length;
    int[] diff = new int[n + 1];

    // 1. Range update
    for (int[] query : queries) {
        int l = query[0], r = query[1], val = query[2];

        diff[l] += val;
        diff[r + 1] -= val;
    }

    // 2. Reconstruct final array using a running prefix sum in O(n) time
    int curSum = 0;
    for (int i = 0; i < n; ++i) {
        curSum += diff[i];
        arr[i] += curSum;
    }

    return arr;
}
```

## 1.5 Sliding Window

### 1.5.1 Fixed Length

```java
public int fixedSlidingWindow(int[] nums, int k) {
    // Track window state here (e.g., currentSum, frequency map, count)

    // 1. Process first k elements: build initial window [0, k - 1]
    for (int i = 0; i < k; i++) {
        // Include nums[i] into window state
    }

    // Initialize ans using the first valid window [0, k - 1]
    int ans = 0;/* evaluate initial window state */

    // 2. Slide window from i = k to n - 1
    // At step i, the window is [i - k + 1, i]
    for (int i = k; i < nums.length; i++) {
        // Add entering element: nums[i]
        // Remove leaving element: nums[i - k]

        // Update ans using current window state
        // ans = Math.max(ans, currentSum);
    }

    return ans;
}

```

### 1.5.2 Dynamic Length

- Observation: If window [i, j] is valid, any sub-window inside it is also valid, and expanding it [i:j+1] is not
  guaranteed to be valid. → For each right index j, we find first left index i that [i:j] valid, that's our max length
  subarray ending at j → i and j only move to the right (right monotonicity)
  ⇒ Sliding window

```java
public int slidingWindow(int[] nums) {
    int ans = 0;
    int l = 0;
    // Track window state here (e.g., sum, frequency map, count)

    for (int r = 0; r < nums.length; r++) {
        // 1. Expand window: include nums[r] into window state

        // 2. Shrink from left while [l:r] is INVALID
        // Stops at the FIRST left index l where [l:r] becomes valid
        while (l <= r && !isValid()) {
            l++;
        }

        // 3. Now [l:r] is guaranteed to be the widest valid window ending at j
        ans = Math.max(ans, j - i + 1); // For longest valid subarray
        // ans += (j - i + 1);            // For count of valid subarrays
    }

    return ans;
}
```

## 1.6 Monotonic stack

- Find next greater/smaller element in array

```java
/**
 * Current element arr[i] = possible answer for elements inside stack
 */
public int[] nextGreaterElements(int[] arr) {
    int n = arr.length;
    int[] res = new int[n];
    Arrays.fill(res, -1); // Default for elements that never find a greater element

    // Store INDICES (not values) so we can compute distances and populate res[]
    // Stack maintains DECREASING values from bottom to top
    Deque<Integer> stack = new ArrayDeque<>();

    for (int i = 0; i < n; i++) {
        // resolve all elements in stack < arr[i], arr[i] is the next greater of those elements
        while (!stack.isEmpty() && arr[stack.peek()] < arr[i]) {
            int idx = stack.pop();
            res[idx] = arr[i]; 
            // res[idx] = i - idx;  // Distance to next greater element (e.g., Daily Temperatures)
        }

        // 2. Push current index onto stack (still waiting for its next greater element)
        stack.push(i);
    }

    return res;
}

```

## 1.7 Sliding Window + Deque

- Find max/min in a sliding window fashion

```java
public int[] maxSlidingWindow(int[] arr, int k) {
    int n = arr.length;
    if (n == 0 || k == 0) return new int[0];

    int[] res = new int[n - k + 1];
    // Deque stores INDICES in strictly decreasing order of their values (front = max)
    Deque<Integer> dq = new ArrayDeque<>();

    for (int i = 0; i < n; i++) {
        // 1. Evict out-of-range indices from the front
        while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
            dq.pollFirst();
        }

        // 2. Maintain monotonic DECREASING order from the back
        // Any element <= arr[i] is permanently dominated and can never be a future max
        while (!dq.isEmpty() && arr[dq.peekLast()] <= arr[i]) {
            dq.pollLast();
        }

        // 3. Push current index to the back
        dq.offerLast(i);
        
        // 4. Record Deque front = window max
        if (i >= k - 1) {
            res[i - k + 1] = arr[dq.peekFirst()];
        }
    }

    return res;
}

```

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

```java
static class Node {
    Node[] links = new Node[26];
    boolean isWord;
}

static class Trie {
    Node root;
    
    Trie() {
        this.root = new Node();
    }
    
    public void insert(String word) {
        Node curr = root;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (curr.links[idx] == null) {
                curr.links[idx] = new Node();
            }
            curr = curr.links[idx];
        }
        curr.isWord = true;
    }
    
    public boolean startWith(String prefix) {
        return findNode(prefix) != null;
    }
    
    public boolean search(String word) {
        Node result = findNode(word);
        return result != null && result.isWord;
    }
    
    private Node findNode(String word) {
        Node curr = root;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (curr.links[idx] == null) return false;
            curr = curr.links[idx];
        }
        return curr;
    }
}
```

# 7. LinkedList

# 8. String

# 9. Design

## 9.1 HashMap

## 9.2 LRU Cache

## 9.3 Circular Queue

# 10. Other

## 10.1 Eratosthene

## 10.2 Power

