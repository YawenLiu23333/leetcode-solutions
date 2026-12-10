class Solution {
    public boolean closeStrings(String word1, String word2) {
        if(word1.length() != word2.length()){
            return false;
        }
        Map<Character, Integer> counter1 = new HashMap<>();
        Map<Character, Integer> counter2 = new HashMap<>();
        for(int i = 0; i < word1.length(); i ++){
            char c = word1.charAt(i);
            char c2 = word2.charAt(i);
            counter1.put(c, counter1.getOrDefault(c, 0) + 1);
            counter2.put(c2, counter2.getOrDefault(c2, 0) + 1);
        }

        if(counter1.equals(counter2)){
            return true;
        }

        if(!counter1.keySet().equals(counter2.keySet())){
            return false;
        }

        List<Integer> freq1 = new ArrayList<>(counter1.values());
        List<Integer> freq2 = new ArrayList<>(counter2.values());

        Collections.sort(freq1);
        Collections.sort(freq2);

        if(!freq1.equals(freq2)){
            return false;
        }

        return true;

    }
}