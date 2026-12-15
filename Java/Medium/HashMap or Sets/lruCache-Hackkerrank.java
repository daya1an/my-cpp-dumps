import java.util.*;

public class Main {

    // Core solution logic (returns formatted string for easy testing)
    public static String getRecentFilesOutput(List<String> operationTypes, List<List<Integer>> operations) {
        
        if (operations.isEmpty() || operationTypes.isEmpty()) return "";
        
        int capacity = operations.get(0).get(0);
        
        if (capacity <= 0) return "";
        
        Map<Integer, Integer> cache = new LinkedHashMap<>(capacity, 0.75f, true) {
            
            @Override
            public boolean removeEldestEntry(Map.Entry <Integer, Integer> eldest) {
                    return size() > capacity;
            }
            
        };
        
        for (int i = 1; i < operationTypes.size(); i++){
            
            List<Integer> args = operations.get(i);
            String op = operationTypes.get(i);
            
            if (op.equals("put"))
                cache.put(args.get(0), args.get(1));                
            else if (op == "get")
                cache.get(args.get(0));
                
        }
        
        List<Integer> result = new ArrayList<>(cache.values());
        Collections.reverse(result);
        
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < result.size(); i++){
            if (i > 0) sb.append(" ");
            sb.append(result.get(i));
        }
        
        return sb.toString();
        
    }

    // Exact HackerRank signature
    public static void recentFiles(List<String> operationTypes, List<List<Integer>> operations) {
        System.out.println(getRecentFilesOutput(operationTypes, operations));
    }

    // Helper to build List<List<Integer>> cleanly
    private static List<List<Integer>> vals(int[]... arrays) {
        List<List<Integer>> list = new ArrayList<>();
        for (int[] arr : arrays) {
            List<Integer> inner = new ArrayList<>();
            for (int v : arr) inner.add(v);
            list.add(inner);
        }
        return list;
    }

    // Test runner
    private static void runTest(int testNum, String description, List<String> ops, List<List<Integer>> values, String expected) {
        String actual = getRecentFilesOutput(ops, values);
        String status = actual.equals(expected) ? "PASS" : "FAIL";
        System.out.printf("Test %2d [%s] - %s%n", testNum, status, description);
        System.out.printf("        Expected: \"%s\" | Actual: \"%s\"%n", expected, actual);
    }

    public static void main(String[] args) {
        // 1. Problem Example 1: Mixed puts, hits, misses, and evictions
        runTest(1, "Sample Example 1 (mixed ops, hits & misses)",
                Arrays.asList("FileListSize", "put", "put", "get", "put", "get", "put", "get", "get", "get"),
                vals(new int[]{3}, new int[]{1, 10}, new int[]{2, 5}, new int[]{1}, new int[]{3, 7},
                     new int[]{2}, new int[]{4, 9}, new int[]{1}, new int[]{3}, new int[]{4}),
                "9 7 5");

        // 2. Problem Example 2: Trailing space in command + immediate eviction
        runTest(2, "Sample Example 2 (trailing space + eviction)",
                Arrays.asList("FileListSize ", "put", "put", "put", "get", "put"),
                vals(new int[]{2}, new int[]{1, 21}, new int[]{2, 32}, new int[]{3, 5}, new int[]{2}, new int[]{4, 41}),
                "41 32");

        // 3. Updating an existing key refreshes its priority without causing eviction
        runTest(3, "Update existing key value & refresh recency",
                Arrays.asList("FileListSize", "put", "put", "put", "put"),
                vals(new int[]{2}, new int[]{1, 100}, new int[]{2, 200}, new int[]{1, 150}, new int[]{3, 300}),
                "300 150");

        // 4. Boundary capacity = 1
        runTest(4, "Capacity = 1 (single-slot eviction & overwrite)",
                Arrays.asList("FileListSize", "put", "get", "put", "put", "get", "put"),
                vals(new int[]{1}, new int[]{1, 10}, new int[]{1}, new int[]{2, 20},
                     new int[]{2, 25}, new int[]{1}, new int[]{3, 30}),
                "30");

        // 5. Boundary capacity = 0
        runTest(5, "Capacity = 0 (always empty)",
                Arrays.asList("FileListSize", "put", "get", "put"),
                vals(new int[]{0}, new int[]{1, 10}, new int[]{1}, new int[]{2, 20}),
                "");

        // 6. Only get operations on an empty cache
        runTest(6, "Only get operations (empty file list)",
                Arrays.asList("FileListSize", "get", "get", "get"),
                vals(new int[]{3}, new int[]{1}, new int[]{2}, new int[]{3}),
                "");

        // 7. Under-capacity cache with reordering via get (no evictions)
        runTest(7, "Under capacity (no evictions, get reordering)",
                Arrays.asList("FileListSize", "put", "put", "put", "get", "get"),
                vals(new int[]{5}, new int[]{10, 1}, new int[]{20, 2}, new int[]{30, 3}, new int[]{10}, new int[]{20}),
                "2 1 3");

        // 8. Cache misses & repeated gets on the same key
        runTest(8, "Cache misses & repeated gets on same key",
                Arrays.asList("FileListSize", "put", "put", "put", "get", "get", "get", "get"),
                vals(new int[]{3}, new int[]{1, 11}, new int[]{2, 22}, new int[]{3, 33},
                     new int[]{99}, new int[]{1}, new int[]{1}, new int[]{100}),
                "11 33 22");

        // 9. Duplicate fileIds across distinct keys + re-inserting an evicted key
        runTest(9, "Duplicate fileIds & re-inserting evicted key",
                Arrays.asList("FileListSize", "put", "put", "put", "put"),
                vals(new int[]{2}, new int[]{1, 500}, new int[]{2, 500}, new int[]{3, 600}, new int[]{1, 700}),
                "700 600");

        // 10. Mixed casing, extra spaces, negative/zero IDs, eviction miss & LRU update
        runTest(10, "Mixed casing, whitespace, negative/zero IDs & churn",
                Arrays.asList("FileListSize", " PUT ", "Put", "put", "GET", "put", "put", "Get ", "put", "put"),
                vals(new int[]{3}, new int[]{1, -10}, new int[]{2, 0}, new int[]{3, 30}, new int[]{1},
                     new int[]{4, 40}, new int[]{5, 50}, new int[]{3}, new int[]{6, 0}, new int[]{4, -40}),
                "-40 0 50");
    }
}
