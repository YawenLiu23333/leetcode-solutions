class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map < Map<Character, Integer>, List <String>> map = new HashMap <>();
        for (int i = 0; i < strs.length; i ++) {
            Map<Character, Integer> count = new HashMap<> ();
            for (int j = 0; j < strs[i].length(); j ++) {
                char c = strs[i].charAt(j);
                count.put(c, count.getOrDefault(c, 0) + 1);
            }
            if (map.containsKey(count)) {
                map.get(count).add(strs[i]);
            } else {
                List <String> temp = new ArrayList<>();
                temp.add(strs[i]);
                map.put(count, temp);
            }
        }
        return new ArrayList<> (map.values());
    }
}