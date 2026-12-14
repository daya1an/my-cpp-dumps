import java.util.*;

public class Main
{
    static int breakLeastChocolates(ArrayList<ArrayList<Integer>> plate) {
        
        if (plate.isEmpty() || plate == null ) return 0;
        
        int maxCount = 0;
        Map<Integer,Integer> gapsTracker = new HashMap<>();
        
        for (ArrayList<Integer> row : plate){
            int pos = 0;
            for (int i = 0; i<row.size()-1; i++){
                
                pos += row.get(i);
                int count = gapsTracker.getOrDefault(pos, 0) +1;
                gapsTracker.put(pos, count);
                maxCount = Math.max(maxCount, count);
            }
        }
        return plate.size() - maxCount;
        
    }
	public static void main(String[] args) {
        // Example 1 (Sample Input): [(3, 2, 2, 1), (5, 3), (4, 4)] -> Expected: 1
        ArrayList<ArrayList<Integer>> plate1 = new ArrayList<>();
        plate1.add(new ArrayList<>(Arrays.asList(3, 2, 2, 1)));
        plate1.add(new ArrayList<>(Arrays.asList(5, 3)));
        plate1.add(new ArrayList<>(Arrays.asList(4, 4)));
        System.out.println("Example 1 Output: " + breakLeastChocolates(plate1));

        // Example 2: [(2, 4, 4), (6, 4), (1, 5, 2, 2), (3, 7)] -> Expected: 1
        ArrayList<ArrayList<Integer>> plate2 = new ArrayList<>();
        plate2.add(new ArrayList<>(Arrays.asList(2, 4, 4)));
        plate2.add(new ArrayList<>(Arrays.asList(6, 4)));
        plate2.add(new ArrayList<>(Arrays.asList(1, 5, 2, 2)));
        plate2.add(new ArrayList<>(Arrays.asList(3, 7)));
        System.out.println("Example 2 Output: " + breakLeastChocolates(plate2));

        // Example 3 (Edge Case - no internal gaps): [(5), (5), (5)] -> Expected: 3
        ArrayList<ArrayList<Integer>> plate3 = new ArrayList<>();
        plate3.add(new ArrayList<>(Arrays.asList(5)));
        plate3.add(new ArrayList<>(Arrays.asList(5)));
        plate3.add(new ArrayList<>(Arrays.asList(5)));
        System.out.println("Example 3 Output: " + breakLeastChocolates(plate3));
    }
}
