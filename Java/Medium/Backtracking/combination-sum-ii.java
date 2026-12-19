class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        
        List<List<Integer>> result = new ArrayList<>();
		
        Arrays.sort(candidates);

        backtrack(candidates, target, 0, new ArrayList<>(), result);
        
        return result;
    }

    void backtrack(int[] c, int rmn, int idx, List<Integer> cur, List<List<Integer>> result){

        if(rmn == 0) {
            result.add(new ArrayList<>(cur));
            return;
        }

        for (int i = idx; i < c.length; i++){
            
            if(c[i] > rmn) break;

            if (i > idx && c[i] == c[i-1]) continue;
            
            cur.add(c[i]);
            backtrack(c, rmn-c[i], i+1, cur, result);
            cur.remove(cur.size() - 1);

        }
    }
}
