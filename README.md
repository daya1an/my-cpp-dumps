## LeetCode (27 Problems: 1 Easy, 19 Medium, 7 Hard)

| Done | # | Problem | Difficulty | Core Pattern | Overlap & Key Mechanics |
| :---: | :---: | --- | --- | --- | --- |
| ⏳ | 1 | **1854. Maximum Population Year** | Easy | Prefix Sum / Sweep Line | Finding the coordinate with peak overlap via prefix sums. |
| ⏳ | 2 | **554. Brick Wall** | Medium | Prefix Sum + HashMap | Exact equivalent to the chocolate bar problem—bricks instead of chocolate bars. |
| ⏳ | 3 | **560. Subarray Sum Equals K** | Medium | Prefix Sum + HashMap | Core prefix sum + `HashMap` frequency counting. |
| ⏳ | 4 | **525. Contiguous Array** | Medium | Prefix Sum + HashMap | Running prefix balance stored in a `HashMap` to find aligned indices. |
| ⏳ | 5 | **974. Subarray Sums Divisible by K** | Medium | Prefix Sum + HashMap | Prefix sum + `HashMap` frequency buckets using remainders. |
| ⏳ | 6 | **1094. Car Pooling** | Medium | Sweep Line / Prefix Sum | Line sweep / prefix sum across 1D intervals to track peak overlap. |
| ⏳ | 7 | **1943. Describe the Painting** | Medium | Sweep Line / Prefix Sum | Marking segment endpoints in a map and sweeping with prefix sums. |
| ⏳ | 8 | **452. Minimum Number of Arrows to Burst Balloons** | Medium | Intervals / Greedy | Geometric sibling—vertical cuts through horizontal segments using a greedy approach. |
| ⏳ | 9 | **622. Design Circular Queue** | Medium | O(1) Data Structure Design | Fixed-capacity ring buffer design with O(1) head/tail operations without built-in queue classes. |
| ⏳ | 10 | **1472. Design Browser History** | Medium | Doubly Linked List / Design | Doubly Linked List pointer management for navigating `visit`, `back`, and `forward` states cleanly. |
| ⏳ | 11 | **380. Insert Delete GetRandom O(1)** | Medium | HashMap + Dynamic Array | Classic compound data-structure design pairing a HashMap with a dynamic array for O(1) updates and lookups. |
| ⏳ | 12 | **981. Time Based Key-Value Store** | Medium | HashMap + Ordered Lists | Key-value store handling historical lookups per key using a HashMap paired with timestamp-ordered lists. |
| ⏳ | 13 | **2622. Cache With Time Limit** | Medium | Cache / TTL Design | TTL-based key-value cache handling expiration durations, overwrites, and active-key counts. |
| ⏳ | 14 | **146. LRU Cache** | Medium | HashMap + Doubly Linked List | Direct match to Recent Files—fixed-capacity cache requiring O(1) `get` and `put` using a HashMap + Doubly Linked List (or `LinkedHashMap`). |
| ⏳ | 15 | **1429. First Unique Number** *(Premium)* | Medium | HashMap + Ordered Map/List | Combines a frequency map with an insertion-ordered map/list to add numbers and retrieve the earliest unique value in O(1). |
| ⏳ | 16 | **1756. Design Most Recently Used Queue** *(Premium)* | Medium | Recency Reordering / Design | Moves the k-th element to the end of a queue on every fetch—direct cousin of recency-reordering problems. |
| ⏳ | 17 | **365. Water and Jug Problem** | Medium | Water Jug / BFS or GCD | Two jugs with infinite water supply and disposal allowed; solvable via BFS/DFS or Bézout's Identity (GCD). |
| ⏳ | 18 | **433. Minimum Genetic Mutation** | Medium | State-Space BFS | Shortest path across valid string states changing one position per step. |
| ⏳ | 19 | **752. Open the Lock** | Medium | State-Space BFS | 4-wheel combination state space with blocked states (`deadends`); shortest transformation via BFS. |
| ⏳ | 20 | **2059. Minimum Operations to Convert Number** | Medium | State-Space BFS | Apply bounded arithmetic transitions (`+`, `-`, `^`) per step to hit a target value in minimum moves. |
| ⏳ | 21 | **460. LFU Cache** | Hard | HashMap + Doubly Linked List | Next step up from LRU—evicts the least frequently used key and breaks ties using LRU recency order. |
| ⏳ | 22 | **432. All O\`one Data Structure** | Hard | HashMap + Doubly Linked List | Tracks string frequencies with O(1) `inc`, `dec`, `getMaxKey`, and `getMinKey` via HashMap + DLL of frequency buckets. |
| ⏳ | 23 | **127. Word Ladder** | Hard | State-Space BFS | Canonical state-transition shortest-path BFS (also great practice for Bidirectional BFS optimization). |
| ⏳ | 24 | **773. Sliding Puzzle** | Hard | State-Space BFS | Closest structural match to multi-jar BFS—encode a 2×3 board configuration as a string/array and find minimum swaps to reach the goal. |
| ⏳ | 25 | **854. K-Similar Strings** | Hard | Advanced State-Space BFS | Heavy state-space branching where greedy transition pruning is required to avoid TLE. |
| ⏳ | 26 | **864. Shortest Path to Get All Keys** | Hard | Bitmask State-Space BFS | Expands the visited state from `(row, col)` to `(row, col, keyBitmask)`. |
| ⏳ | 27 | **1263. Minimum Moves to Move a Box to Their Target Location** | Hard | Coupled Multi-State BFS | Sokoban-style state space coupling two interacting positions (player + box) with nested reachability checks. |

---

## HackerRank (15 Problems: 2 Easy, 11 Medium, 2 Hard)

| Done | # | Problem | Difficulty | Core Pattern / Track | Overlap & Key Mechanics |
| :---: | :---: | --- | --- | --- | --- |
| ⏳ | 1 | **Equal Stacks** | Easy | Prefix Sum / Alignment | Converts piece lengths into cumulative heights (prefix sums) to find the highest aligned point across rows. |
| ⏳ | 2 | **Sherlock and Array** | Easy | Prefix Sum | Uses running prefix sums to locate an exact split point. |
| ⏳ | 3 | **Gridland Metro** | Medium | Intervals / Complement Math | Row-based horizontal segments with large coordinates solved via complement math (`total - covered`). |
| ⏳ | 4 | **Count Triplets** | Medium | HashMap Frequency | Single-pass `HashMap` frequency counting to avoid O(N²) scans. |
| ⏳ | 5 | **Queue using Two Stacks** | Medium | Queues / Design | Command-driven data structure design implementing amortized O(1) enqueue, dequeue, and peek operations. |
| ⏳ | 6 | **Simple Text Editor** | Medium | Stacks / Design | Simulates stateful `append`, `delete`, `print`, and `undo` operations from an operation-command list. |
| ⏳ | 7 | **Java Dequeue** | Medium | Java Collections / Deque | Maintains a sliding window of fixed capacity M using a `Deque` and frequency map to track unique elements in O(N). |
| ⏳ | 8 | **Deque-STL** | Medium | C++ / Deque | Fixed-size window eviction and monotonic ordering using a double-ended queue. |
| ⏳ | 9 | **Frequency Queries** | Medium | Dictionaries & HashMaps | Processes a stream of insert, delete, and exact-frequency lookup queries in O(1) using dual HashMaps. |
| ⏳ | 10 | **Die Hard 3** | Medium | Water Jug / BFS or GCD | Classic 2-jug reachability problem (`a`, `b`, `c` capacities) asking whether exact volume `c` can be measured. |
| ⏳ | 11 | **Down to Zero II** | Medium | State-Space BFS | Minimize operations to reduce `N` to `0` using two state-transition rules (factor split or decrement). |
| ⏳ | 12 | **Snakes and Ladders: The Quickest Way Up** | Medium | State-Space BFS | Unweighted shortest path over 1–6 step transitions with forced teleportation states. |
| ⏳ | 13 | **Castle on the Grid** | Medium | Grid State-Space BFS | Minimum moves on a grid where a single transition slides across multiple cells until hitting an obstacle. |
| ⏳ | 14 | **Array Manipulation** | Hard | Sweep Line / Prefix Sum | Coordinate boundary marking + prefix sum sweep to find the peak overlap along a 1D line. |
| ⏳ | 15 | **Abstract Classes - Polymorphism** | Hard | C++ / Data Structures | Implements an LRU Cache (`set`/`get`) by extending a base `Cache` class with a HashMap and Doubly Linked List. |
