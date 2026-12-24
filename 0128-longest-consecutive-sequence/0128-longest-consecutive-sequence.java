class Solution {
    public int longestConsecutive(int[] nums) {
        Set <Integer> set = new HashSet<>();
        for (int n : nums) {
            set.add(n);
        }

        int res = 0;

        for (int n: set) {
            if (! set.contains(n - 1)) {
                int maxSoFar = 1;
                while (set.contains(n + maxSoFar)) {
                    maxSoFar ++;
                }
                res = Math.max(res, maxSoFar);
            }
        }
        return res;

    }
}