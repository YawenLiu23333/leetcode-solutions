class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map <Integer, Integer> map = new HashMap<>();
        for (int n : nums) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }

        PriorityQueue <int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[1], a[1]));
        for (Map.Entry <Integer, Integer> entry: map.entrySet()) {
            int n = entry.getKey();
            int freq = entry.getValue();
            pq.offer(new int[] {n, freq});
        }

        int[] res = new int[k];


        for (int idx = 0; idx < k; idx ++) {
            res[idx] = pq.poll()[0];
  
        }
        return res;

    }
}