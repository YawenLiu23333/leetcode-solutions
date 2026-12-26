class Solution {
    public boolean isAnagram(String s, String t) {
        int[] ress = new int[26];
        int[] rest = new int[26];

        for (char c: s.toCharArray()) {
            ress[c - 'a'] ++;
        }

        for (char c: t.toCharArray()) {
            rest[c - 'a'] ++;
        }

        return Arrays.equals(ress, rest);
    }
}