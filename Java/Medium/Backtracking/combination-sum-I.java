class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        
        List<List<Integer>> result = new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    void backtrack(int[] c, int rmn, int start, List<Integer> cur, List<List<Integer>> result){

        if (rmn == 0){
            result.add(new ArrayList<>(cur));
            return;
        }

        for (int i = start; i<c.length; i++){
            if (c[i] > rmn) continue;
            cur.add(c[i]);
            backtrack(c, rmn - c[i], i, cur, result);
            cur.remove(cur.size()-1);
        }
    }
}

// 2ms & Production ready
