class Solution {
    public String frequencySort(String s) {
        int[] freq = new int[128];
        for (char c: s.toCharArray()) {
            freq[(int) c] ++;
        }

        PriorityQueue <int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
        for (int i =0; i < freq.length; i ++) {
            if (freq[i] > 0) {
                pq.offer(new int[]{freq[i], i});
            }
        }

        char[] res = new char[s.length()];
        int idx = 0;
        while (!pq.isEmpty()) {
            int[] pair = pq.poll();
            int fre = pair[0];
            char c = (char) pair[1];
            for (int i =0; i < fre; i ++) {
                res[idx ++] = c;
            }
        }
  
        return new String(res);
    }
}