class Solution {
    public int maxOperations(int[] nums, int k) {
        Map <Integer, Integer> map = new HashMap<>();
        int res = 0;

        for(int n: nums){
            
            int target = k - n;
            if(map.containsKey(target)){
                map.put(target, map.get(target) -1);
                if(map.get(target) == 0){
                    map.remove(target);
                }
                res += 1;
            } else{
                map.put(n, map.getOrDefault(n, 0) + 1);
            }
        }

        return res;
        }
    }
