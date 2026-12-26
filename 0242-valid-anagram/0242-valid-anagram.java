class Solution {
    public boolean isAnagram(String s, String t) {
        int[] res = new int[26];
        if (s.length() != t.length()) {
            return false;
        }

        for (int i = 0; i < s.length(); i ++) {
            char c = s.charAt(i);
            char c2 = t.charAt(i);
            res[c - 'a'] ++;
            res[c2 - 'a'] --;
        }

        for (int n: res) {
            if (n != 0) {
                return false;
            }
        }
        return true;

    }
}