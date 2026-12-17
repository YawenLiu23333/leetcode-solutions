class Solution {
    public int longestConsecutive(int[] nums) {
        int res = 0;
        Set <Integer> set = new HashSet<>();
        for (int n: nums) {
            set.add(n);
        }

        for (int num: set) {
            if (!set.contains(num - 1)) {
                int lon = 1;
                while (set.contains(num + lon)) {
                    lon += 1;
                }
                res = Math.max(res, lon);
            }
        }
        return res;
    }
}