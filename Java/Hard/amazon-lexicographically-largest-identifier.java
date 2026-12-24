/*
Given a string key of lowercase English letters, return the lexicographically largest identifier you can build from it with the steps below.

Positions in key are 1-based, and n is the length of key. The identifier starts empty, and the current range starts as [l, r] = [1, n]. While the range is not empty (l <= r), do one round:

Pick any position i with l <= i <= r.
Append key[i] to the end of identifier.
Keep either the left part [l, i - 1] or the right part [i + 1, r] as the new range, and throw the other part away for good. The kept part may be empty, and then the process stops.
Note: a string a is lexicographically larger than a string b if, at the first position where they differ, a has the later letter in the alphabet, or if b is a prefix of a and a is longer.
*/
import java.util.*;
class Solution {
    public String largestIdentifier(String key) {
        
        if (key.isEmpty()) return "";
        
        char maxChar = 'a';

        for (char c : key.toCharArray()) {
            if (c > maxChar) maxChar = c;
        }

        StringBuilder prefix = new StringBuilder();
        List<String> gaps = new ArrayList<>();
        int gi = 0, n = key.length();
        
        
        for (int i = 0; i < n; i++){

            if (key.charAt(i) == maxChar){
                
                prefix.append(key.charAt(i));
                
                if (i > gi) gaps.add(key.substring(gi, i));
                
                gi = i+1;
            }
            
        }

        gaps.add(key.substring(gi));
        
        String suffix = "";
        
        for (String gap : gaps){
            
            String temp  = largestIdentifier(gap);
            
            if (temp.compareTo(suffix) > 0)  suffix = temp;
        }
        
        prefix.append(suffix);
        
        return prefix.toString();
    }
}

public class Main {
    private static int passed = 0;
    private static int total = 0;

    private static void runTest(int id, String description, String input, String expected) {
        total++;
        Solution sol = new Solution();

        long start = System.nanoTime();
        String actual = sol.largestIdentifier(input);
        long elapsedMs = (System.nanoTime() - start) / 1_000_000;

        boolean ok = expected.equals(actual);
        if (ok) passed++;

        String status = ok ? "PASS" : "FAIL";
        System.out.printf("Test %2d [%s] (%3d ms) - %s%n", id, status, elapsedMs, description);
        if (!ok) {
            System.out.printf("        Input   : %s%n", preview(input));
            System.out.printf("        Expected: %s%n", preview(expected));
            System.out.printf("        Actual  : %s%n", preview(actual));
        }
    }

    private static String preview(String s) {
        if (s == null) return "null";
        if (s.length() <= 40) return "\"" + s + "\"";
        return "\"" + s.substring(0, 20) + "..." + s.substring(s.length() - 15)
                + "\" (len=" + s.length() + ")";
    }

    private static String repeat(String s, int count) {
        StringBuilder sb = new StringBuilder(s.length() * count);
        for (int i = 0; i < count; i++) sb.append(s);
        return sb.toString();
    }

    public static void main(String[] args) {
        // --- 1. Official Problem Examples ---
        runTest(1, "Example 1: general mixed string", "ebcza", "zecb");
        runTest(2, "Example 2: max at the very end", "bacd", "dcba");
        runTest(3, "Example 3: left vs right gap choice", "abdac", "dca");
        runTest(4, "Example 4: symmetric tie between left & right", "bacab", "cba");
        runTest(5, "Example 5: duplicate max at both ends", "zyxz", "zzyx");
        runTest(6, "Example 6: 3 copies of max, outside-in", "cbacbca", "cccba");

        // --- 2. Minimal & Uniform Inputs ---
        runTest(7, "Single character (min)", "a", "a");
        runTest(8, "Single character (max)", "z", "z");
        runTest(9, "Two characters ascending", "ab", "ba");
        runTest(10, "Two characters descending", "ba", "ba");
        runTest(11, "Two identical characters", "mm", "mm");
        runTest(12, "All identical characters", "zzzzz", "zzzzz");

        // --- 3. Monotonic & Full-Alphabet Depth (26 levels) ---
        runTest(13, "Strictly ascending", "abcdef", "fedcba");
        runTest(14, "Strictly descending", "fedcba", "fedcba");
        runTest(15, "Full alphabet a-z (max depth 26)",
                "abcdefghijklmnopqrstuvwxyz", "zyxwvutsrqponmlkjihgfedcba");
        runTest(16, "Full alphabet z-a (max depth 26)",
                "zyxwvutsrqponmlkjihgfedcba", "zyxwvutsrqponmlkjihgfedcba");

        // --- 4. Lexicographical Tie-Breakers ---
        runTest(17, "Prefix tie-breaker (longer right gap wins)", "bzba", "zba");
        runTest(18, "Prefix tie-breaker (longer left gap wins)", "bazb", "zba");
        runTest(19, "Deep tie-breaker (differs at 3rd char)", "cbazcbb", "zcbb");

        // --- 5. Multi-Copy Max & Gap Positions ---
        runTest(20, "Winning gap is in the middle", "azbzcyzaz", "zzzzyc");
        runTest(21, "Winning gap is before first max", "xyzaazb", "zzyx");
        runTest(22, "Winning gap is after last max", "azbzyx", "zzyx");
        runTest(23, "Adjacent max chars (empty inner gaps)", "abzzzc", "zzzc");
        runTest(24, "Alternating max and increasing chars", "zazbzczdz", "zzzzzd");
        runTest(25, "Nested multi-level gaps", "ecebdbce", "eeedcb");

        // --- 6. Performance / Stress Tests (n = 10^5) ---
        String allA = repeat("a", 100_000);
        runTest(26, "Stress: 100,000 identical chars", allA, allA);

        String bigSplit = repeat("a", 50_000) + "z" + repeat("a", 49_999);
        runTest(27, "Stress: single max splitting 50k vs 49,999",
                bigSplit, "z" + repeat("a", 50_000));

        String alternating = repeat("za", 50_000);
        runTest(28, "Stress: alternating 'za' (50,000 max chars)",
                alternating, repeat("z", 50_000) + "a");

        String repeatedAlphabet = repeat("abcdefghijklmnopqrstuvwxyz", 3_846); // len = 99,996
        runTest(29, "Stress: 26-letter alphabet repeated (~100k chars)",
                repeatedAlphabet, repeat("z", 3_846) + "yxwvutsrqponmlkjihgfedcba");

        System.out.printf("%nSummary: %d / %d tests passed.%n", passed, total);
    }
}
