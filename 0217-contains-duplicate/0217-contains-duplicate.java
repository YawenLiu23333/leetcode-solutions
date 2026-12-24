class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set <Integer> set = new HashSet<>();
        boolean duplicate = false;
        for (int n: nums) {
            if (!set.add(n)) {
                duplicate = true;
            }
        }
        return duplicate;
    }
}