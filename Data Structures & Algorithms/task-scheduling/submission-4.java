class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        int maxFreq = 0;

        for(char ch : tasks)
        {
            int index = ch - 'A';
            freq[index]++;

            if(freq[index] > maxFreq)
            {
                maxFreq = freq[index];
            }
        }

        int maxCount = 0;
        for(int count : freq)
        {
            if(count == maxFreq)
            {
                maxCount++;
            }
        }

        int frameCycle = (maxFreq - 1) * (n + 1) + maxCount;
        return Math.max(tasks.length, frameCycle);
    }
}
