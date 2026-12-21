class Solution {
    public int[] countBits(int n) {
        
        int[] ans = new int[n+1]; 
        ans[0] = 0;
        for (int i = 1; i <= n; i++){
            // ans[i] = Math.abs(ans[i/2]) + i%2; // 3 ms
            ans[i] = ans[i>>1] + (i & 1); // 2ms & best
        }
        return ans;
    }
}
