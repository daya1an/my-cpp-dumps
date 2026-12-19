class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        
        int[] list = new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9};

        List<List<Integer>> result = new ArrayList<>();
        backTrack(list, k, n, 0, new ArrayList<>(), result);
        return result;
    }

    void backTrack(int [] list, int k, int n, int idx, List<Integer> cur, List<List<Integer>> result ){

        if (cur.size() == k) {
            if (n == 0) result.add(new ArrayList<>(cur));
            return;
        }

        for (int i = idx; i < list.length; i++){

            if (list[i] > n) break;

            cur.add(list[i]);
            
            backTrack(list, k, n - list[i], i+1, cur, result);
            cur.remove(cur.size() - 1);
        }

    }

}

// 0ms && production ready
