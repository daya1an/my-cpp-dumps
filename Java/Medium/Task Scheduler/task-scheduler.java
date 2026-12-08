class Solution {
    public int leastInterval(char[] tasks, int n) {
        
        // Calculate Frequency of each task
        int[] frqs = new int[26];

        for (char task : tasks)  frqs[task - 'A']++;

        // Find the Task with Max Frequency
        int maxFrq =  0;
        
        for (int frq : frqs) maxFrq = Math.max(maxFrq,frq);

        // Count the how many tasks have Max Frequency
        int count = 0;

        for (int frq : frqs) if (maxFrq == frq) count++;

        // Calculate the result
        int result = (maxFrq - 1) * (n+1) + count;

        return Math.max(tasks.length, result);

    }
}

// 0 ms  or 2 ms
