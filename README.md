## LeetCode (27 Problems: 1 Easy, 19 Medium, 7 Hard)

### Easy (1)
- [ ] **1854. Maximum Population Year** — *Prefix Sum / Sweep Line* — Finding the coordinate with peak overlap via prefix sums.

### Medium (19)
- [ ] **554. Brick Wall** — *Prefix Sum + HashMap* — Exact equivalent to the chocolate bar problem—bricks instead of chocolate bars.
- [ ] **560. Subarray Sum Equals K** — *Prefix Sum + HashMap* — Core prefix sum + `HashMap` frequency counting.
- [ ] **525. Contiguous Array** — *Prefix Sum + HashMap* — Running prefix balance stored in a `HashMap` to find aligned indices.
- [ ] **974. Subarray Sums Divisible by K** — *Prefix Sum + HashMap* — Prefix sum + `HashMap` frequency buckets using remainders.
- [ ] **1094. Car Pooling** — *Sweep Line / Prefix Sum* — Line sweep / prefix sum across 1D intervals to track peak overlap.
- [ ] **1943. Describe the Painting** — *Sweep Line / Prefix Sum* — Marking segment endpoints in a map and sweeping with prefix sums.
- [ ] **452. Minimum Number of Arrows to Burst Balloons** — *Intervals / Greedy* — Geometric sibling—vertical cuts through horizontal segments using a greedy approach.
- [ ] **622. Design Circular Queue** — *O(1) Data Structure Design* — Fixed-capacity ring buffer design with O(1) head/tail operations without built-in queue classes.
- [ ] **1472. Design Browser History** — *Doubly Linked List / Design* — Doubly Linked List pointer management for navigating `visit`, `back`, and `forward` states cleanly.
- [ ] **380. Insert Delete GetRandom O(1)** — *HashMap + Dynamic Array* — Classic compound data-structure design pairing a HashMap with a dynamic array for O(1) updates and lookups.
- [ ] **981. Time Based Key-Value Store** — *HashMap + Ordered Lists* — Key-value store handling historical lookups per key using a HashMap paired with timestamp-ordered lists.
- [ ] **2622. Cache With Time Limit** — *Cache / TTL Design* — TTL-based key-value cache handling expiration durations, overwrites, and active-key counts.
- [ ] **146. LRU Cache** — *HashMap + Doubly Linked List* — Direct match to Recent Files—fixed-capacity cache requiring O(1) `get` and `put` using a HashMap + Doubly Linked List (or `LinkedHashMap`).
- [ ] **1429. First Unique Number** *(Premium)* — *HashMap + Ordered Map/List* — Combines a frequency map with an insertion-ordered map/list to add numbers and retrieve the earliest unique value in O(1).
- [ ] **1756. Design Most Recently Used Queue** *(Premium)* — *Recency Reordering / Design* — Moves the k-th element to the end of a queue on every fetch—direct cousin of recency-reordering problems.
- [ ] **365. Water and Jug Problem** — *Water Jug / BFS or GCD* — Two jugs with infinite water supply and disposal allowed; solvable via BFS/DFS or Bézout's Identity (GCD).
- [ ] **433. Minimum Genetic Mutation** — *State-Space BFS* — Shortest path across valid string states changing one position per step.
- [ ] **752. Open the Lock** — *State-Space BFS* — 4-wheel combination state space with blocked states (`deadends`); shortest transformation via BFS.
- [ ] **2059. Minimum Operations to Convert Number** — *State-Space BFS* — Apply bounded arithmetic transitions (`+`, `-`, `^`) per step to hit a target value in minimum moves.

### Hard (7)
- [ ] **460. LFU Cache** — *HashMap + Doubly Linked List* — Next step up from LRU—evicts the least frequently used key and breaks ties using LRU recency order.
- [ ] **432. All O\`one Data Structure** — *HashMap + Doubly Linked List* — Tracks string frequencies with O(1) `inc`, `dec`, `getMaxKey`, and `getMinKey` via HashMap + DLL of frequency buckets.
- [ ] **127. Word Ladder** — *State-Space BFS* — Canonical state-transition shortest-path BFS (also great practice for Bidirectional BFS optimization).
- [ ] **773. Sliding Puzzle** — *State-Space BFS* — Closest structural match to multi-jar BFS—encode a 2×3 board configuration as a string/array and find minimum swaps to reach the goal.
- [ ] **854. K-Similar Strings** — *Advanced State-Space BFS* — Heavy state-space branching where greedy transition pruning is required to avoid TLE.
- [ ] **864. Shortest Path to Get All Keys** — *Bitmask State-Space BFS* — Expands the visited state from `(row, col)` to `(row, col, keyBitmask)`.
- [ ] **1263. Minimum Moves to Move a Box to Their Target Location** — *Coupled Multi-State BFS* — Sokoban-style state space coupling two interacting positions (player + box) with nested reachability checks.

---

## HackerRank (15 Problems: 2 Easy, 11 Medium, 2 Hard)

### Easy (2)
- [ ] **Equal Stacks** — *Prefix Sum / Alignment* — Converts piece lengths into cumulative heights (prefix sums) to find the highest aligned point across rows.
- [ ] **Sherlock and Array** — *Prefix Sum* — Uses running prefix sums to locate an exact split point.

### Medium (11)
- [ ] **Gridland Metro** — *Intervals / Complement Math* — Row-based horizontal segments with large coordinates solved via complement math (`total - covered`).
- [ ] **Count Triplets** — *HashMap Frequency* — Single-pass `HashMap` frequency counting to avoid O(N²) scans.
- [ ] **Queue using Two Stacks** — *Queues / Design* — Command-driven data structure design implementing amortized O(1) enqueue, dequeue, and peek operations.
- [ ] **Simple Text Editor** — *Stacks / Design* — Simulates stateful `append`, `delete`, `print`, and `undo` operations from an operation-command list.
- [ ] **Java Dequeue** — *Java Collections / Deque* — Maintains a sliding window of fixed capacity M using a `Deque` and frequency map to track unique elements in O(N).
- [ ] **Deque-STL** — *C++ / Deque* — Fixed-size window eviction and monotonic ordering using a double-ended queue.
- [ ] **Frequency Queries** — *Dictionaries & HashMaps* — Processes a stream of insert, delete, and exact-frequency lookup queries in O(1) using dual HashMaps.
- [ ] **Die Hard 3** — *Water Jug / BFS or GCD* — Classic 2-jug reachability problem (`a`, `b`, `c` capacities) asking whether exact volume `c` can be measured.
- [ ] **Down to Zero II** — *State-Space BFS* — Minimize operations to reduce `N` to `0` using two state-transition rules (factor split or decrement).
- [ ] **Snakes and Ladders: The Quickest Way Up** — *State-Space BFS* — Unweighted shortest path over 1–6 step transitions with forced teleportation states.
- [ ] **Castle on the Grid** — *Grid State-Space BFS* — Minimum moves on a grid where a single transition slides across multiple cells until hitting an obstacle.

### Hard (2)
- [ ] **Array Manipulation** — *Sweep Line / Prefix Sum* — Coordinate boundary marking + prefix sum sweep to find the peak overlap along a 1D line.
- [ ] **Abstract Classes - Polymorphism** — *C++ / Data Structures* — Implements an LRU Cache (`set`/`get`) by extending a base `Cache` class with a HashMap and Doubly Linked List.
