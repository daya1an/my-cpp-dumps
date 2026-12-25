/*
Given an array of closed intervals where intervals[i] = [start_i, end_i], merge every pair of overlapping intervals.

Return the non-overlapping intervals that cover every interval in the input, sorted by start time. Intervals that share an endpoint are considered overlapping.

Function
merge(intervals: int[][]) → int[][]
Examples
Example 1
intervals = [[1,3],[2,6],[8,10],[15,18]]
return = [[1,6],[8,10],[15,18]]
Intervals [1,3] and [2,6] overlap, so they merge into [1,6].

Example 2
intervals = [[1,4],[4,5]]
return = [[1,5]]
The intervals share endpoint 4, so they merge into [1,5].

Example 3
intervals = [[8,10],[1,4],[2,3],[15,18],[6,9],[3,7],[17,20],[12,12]]
return = [[1,10],[12,12],[15,20]]
The intervals are intentionally unsorted. After sorting by start time, [1,4], [2,3], [3,7], [6,9], and [8,10] form one connected overlap chain and merge into [1,10]. Interval [12,12] remains separate, while [15,18] and [17,20] merge into [15,20].

Constraints
1 <= intervals.length <= 10^4
intervals[i].length == 2
0 <= start_i <= end_i <= 10^4
*/


import java.util.*;

public class Main {

    private static int passed = 0;
    private static int total = 0;

    public static int[][] merge(int[][] intervals) {
        
        // Write your solution here.
        
        Arrays.sort( intervals, (a,b) -> Integer.compare(a[0], b[0]));
        
        List<int[]> result = new ArrayList<>();
        
        
        for (int[] cur : intervals){
            
            int[] last = result.isEmpty() ? null : result.get(result.size() - 1);
            
            if (last != null && last[1] >= cur[0]){
                last[1] = Math.max(last[1], cur[1]);
            } else {
                result.add(cur);
            }
        }
        
        return result.toArray(new int[0][]);
    }

    // --- Test Harness Helpers ---

    private static int[][] deepCopy(int[][] arr) {
        int[][] copy = new int[arr.length][];
        for (int i = 0; i < arr.length; i++) {
            copy[i] = Arrays.copyOf(arr[i], arr[i].length);
        }
        return copy;
    }

    private static String preview(int[][] arr) {
        if (arr == null) return "null";
        if (arr.length <= 10) return Arrays.deepToString(arr);
        return "[" + Arrays.toString(arr[0]) + ", " + Arrays.toString(arr[1])
                + ", ... , " + Arrays.toString(arr[arr.length - 1])
                + "] (len=" + arr.length + ")";
    }

    private static void runTest(int id, String description, int[][] input, int[][] expected) {
        total++;
        int[][] inputCopy = deepCopy(input);

        long start = System.nanoTime();
        int[][] actual = merge(inputCopy);
        long elapsedMs = (System.nanoTime() - start) / 1_000_000;

        boolean ok = Arrays.deepEquals(expected, actual);
        if (ok) passed++;

        String status = ok ? "PASS" : "FAIL";
        System.out.printf("Test %2d [%s] (%3d ms) - %s%n", id, status, elapsedMs, description);
        if (!ok) {
            System.out.printf("        Input   : %s%n", preview(input));
            System.out.printf("        Expected: %s%n", preview(expected));
            System.out.printf("        Actual  : %s%n", preview(actual));
        }
    }

    public static void main(String[] args) {
        // --- 1. Official Problem Examples ---
        runTest(1, "Example 1: standard partial overlap + disjoint",
                new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}},
                new int[][]{{1, 6}, {8, 10}, {15, 18}});

        runTest(2, "Example 2: intervals sharing an endpoint",
                new int[][]{{1, 4}, {4, 5}},
                new int[][]{{1, 5}});

        runTest(3, "Example 3: unsorted overlap chain + point interval",
                new int[][]{{8, 10}, {1, 4}, {2, 3}, {15, 18}, {6, 9}, {3, 7}, {17, 20}, {12, 12}},
                new int[][]{{1, 10}, {12, 12}, {15, 20}});

        // --- 2. Empty & Minimal Inputs ---
        runTest(4, "Empty input array",
                new int[][]{},
                new int[][]{});

        runTest(5, "Single normal interval",
                new int[][]{{5, 10}},
                new int[][]{{5, 10}});

        runTest(6, "Single zero-length point interval",
                new int[][]{{0, 0}},
                new int[][]{{0, 0}});

        // --- 3. Disjoint (No Merges) ---
        runTest(7, "Already sorted disjoint intervals",
                new int[][]{{1, 2}, {4, 5}, {7, 8}},
                new int[][]{{1, 2}, {4, 5}, {7, 8}});

        runTest(8, "Reverse-sorted disjoint intervals",
                new int[][]{{10, 12}, {5, 7}, {1, 3}},
                new int[][]{{1, 3}, {5, 7}, {10, 12}});

        runTest(9, "Gap of 1 between intervals (must NOT merge)",
                new int[][]{{1, 2}, {3, 4}, {5, 6}},
                new int[][]{{1, 2}, {3, 4}, {5, 6}});

        // --- 4. Touching Endpoints & Point Intervals ---
        runTest(10, "Unsorted chain of touching intervals",
                new int[][]{{5, 6}, {1, 2}, {4, 5}, {2, 3}, {3, 4}},
                new int[][]{{1, 6}});

        runTest(11, "Point interval touching left endpoint",
                new int[][]{{5, 5}, {5, 10}},
                new int[][]{{5, 10}});

        runTest(12, "Point interval touching right endpoint",
                new int[][]{{1, 5}, {5, 5}},
                new int[][]{{1, 5}});

        runTest(13, "Point interval inside + touching intervals",
                new int[][]{{1, 5}, {3, 3}, {5, 8}},
                new int[][]{{1, 8}});

        runTest(14, "Multiple distinct unsorted point intervals",
                new int[][]{{3, 3}, {1, 1}, {2, 2}},
                new int[][]{{1, 1}, {2, 2}, {3, 3}});

        runTest(15, "Duplicate point intervals",
                new int[][]{{4, 4}, {4, 4}, {4, 4}},
                new int[][]{{4, 4}});

        // --- 5. Containment / Nested Intervals ---
        runTest(16, "Second interval completely inside first",
                new int[][]{{1, 10}, {2, 5}},
                new int[][]{{1, 10}});

        runTest(17, "Deeply nested intervals, unsorted",
                new int[][]{{4, 5}, {1, 10}, {2, 9}, {3, 8}},
                new int[][]{{1, 10}});

        runTest(18, "One mega-interval swallowing many disjoint intervals",
                new int[][]{{2, 3}, {5, 6}, {8, 9}, {1, 10}},
                new int[][]{{1, 10}});

        runTest(19, "Same start time, different end times (unsorted)",
                new int[][]{{1, 4}, {1, 2}, {1, 8}, {1, 5}},
                new int[][]{{1, 8}});

        runTest(20, "Different start times, same end time (unsorted)",
                new int[][]{{4, 10}, {1, 10}, {7, 10}, {10, 10}},
                new int[][]{{1, 10}});

        // --- 6. Duplicate Intervals ---
        runTest(21, "All identical intervals",
                new int[][]{{2, 6}, {2, 6}, {2, 6}},
                new int[][]{{2, 6}});

        runTest(22, "Duplicates mixed with overlaps and disjoint intervals",
                new int[][]{{5, 7}, {1, 3}, {5, 7}, {2, 4}, {1, 3}, {9, 10}},
                new int[][]{{1, 4}, {5, 7}, {9, 10}});

        // --- 7. Complex Unsorted Chains & Bridges ---
        runTest(23, "Reverse-ordered overlapping chain",
                new int[][]{{8, 10}, {6, 9}, {4, 7}, {2, 5}, {1, 3}},
                new int[][]{{1, 10}});

        runTest(24, "Late bridge interval connecting separate groups",
                new int[][]{{1, 3}, {6, 8}, {10, 12}, {2, 11}},
                new int[][]{{1, 12}});

        runTest(25, "Alternating overlapping pairs and gaps",
                new int[][]{{1, 4}, {3, 5}, {7, 9}, {8, 10}, {12, 15}, {14, 16}},
                new int[][]{{1, 5}, {7, 10}, {12, 16}});

        runTest(26, "Mixed: duplicates, nested, touching, points, unsorted",
                new int[][]{{10, 10}, {1, 5}, {2, 3}, {5, 6}, {1, 5}, {8, 9}, {9, 10}, {12, 15}, {14, 14}},
                new int[][]{{1, 6}, {8, 10}, {12, 15}});

        // --- 8. Negative Coordinates & Zero Crossing ---
        runTest(27, "All negative intervals (unsorted)",
                new int[][]{{-10, -5}, {-7, -2}, {-20, -15}},
                new int[][]{{-20, -15}, {-10, -2}});

        runTest(28, "Intervals crossing zero and touching at 0",
                new int[][]{{-5, 0}, {0, 5}, {-3, 2}},
                new int[][]{{-5, 5}});

        runTest(29, "Negative touching + negative disjoint + zero endpoint",
                new int[][]{{-10, -8}, {-8, -6}, {-5, -3}, {-1, 0}},
                new int[][]{{-10, -6}, {-5, -3}, {-1, 0}});

        // --- 9. 32-bit Integer Boundaries ---
        runTest(30, "MIN_VALUE and MAX_VALUE disjoint",
                new int[][]{{Integer.MAX_VALUE - 5, Integer.MAX_VALUE}, {Integer.MIN_VALUE, Integer.MIN_VALUE + 5}},
                new int[][]{{Integer.MIN_VALUE, Integer.MIN_VALUE + 5}, {Integer.MAX_VALUE - 5, Integer.MAX_VALUE}});

        runTest(31, "Full 32-bit int range swallowing interior intervals",
                new int[][]{{Integer.MIN_VALUE, Integer.MAX_VALUE}, {-100, 100}, {0, 0}},
                new int[][]{{Integer.MIN_VALUE, Integer.MAX_VALUE}});

        runTest(32, "Extreme boundary point intervals (MIN_VALUE, 0, MAX_VALUE)",
                new int[][]{{Integer.MAX_VALUE, Integer.MAX_VALUE}, {Integer.MIN_VALUE, Integer.MIN_VALUE}, {0, 0}},
                new int[][]{{Integer.MIN_VALUE, Integer.MIN_VALUE}, {0, 0}, {Integer.MAX_VALUE, Integer.MAX_VALUE}});

        runTest(33, "Large positive coordinates touching near MAX_VALUE",
                new int[][]{{2_000_000_000, Integer.MAX_VALUE}, {1_500_000_000, 2_000_000_000}},
                new int[][]{{1_500_000_000, Integer.MAX_VALUE}});

        // --- 10. Stress / Performance Tests (N = 100,000) ---
        int n = 100_000;

        int[][] stressDisjoint = new int[n][2];
        int[][] expectedDisjoint = new int[n][2];
        for (int i = 0; i < n; i++) {
            int rev = n - 1 - i;
            stressDisjoint[i] = new int[]{2 * rev, 2 * rev + 1};
            expectedDisjoint[i] = new int[]{2 * i, 2 * i + 1};
        }
        runTest(34, "Stress: 100,000 reverse-sorted disjoint intervals",
                stressDisjoint, expectedDisjoint);

        int[][] stressChain = new int[n][2];
        for (int i = 0; i < n; i++) {
            int s = n - 1 - i;
            stressChain[i] = new int[]{s, s + 1};
        }
        runTest(35, "Stress: 100,000 touching intervals merging into 1",
                stressChain, new int[][]{{0, n}});

        int[][] stressIdentical = new int[n][2];
        for (int i = 0; i < n; i++) {
            stressIdentical[i] = new int[]{42, 99};
        }
        runTest(36, "Stress: 100,000 identical intervals",
                stressIdentical, new int[][]{{42, 99}});

        int groups = 50_000;
        int[][] stressShuffled = new int[groups * 2][2];
        int[][] expectedShuffled = new int[groups][2];
        for (int g = 0; g < groups; g++) {
            stressShuffled[2 * g] = new int[]{10 * g, 10 * g + 4};
            stressShuffled[2 * g + 1] = new int[]{10 * g + 2, 10 * g + 6};
            expectedShuffled[g] = new int[]{10 * g, 10 * g + 6};
        }
        Random rand = new Random(42);
        for (int i = stressShuffled.length - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            int[] tmp = stressShuffled[i];
            stressShuffled[i] = stressShuffled[j];
            stressShuffled[j] = tmp;
        }
        runTest(37, "Stress: 100,000 shuffled overlapping pairs -> 50,000 merged",
                stressShuffled, expectedShuffled);

        System.out.printf("%nSummary: %d / %d tests passed.%n", passed, total);
    }
}
