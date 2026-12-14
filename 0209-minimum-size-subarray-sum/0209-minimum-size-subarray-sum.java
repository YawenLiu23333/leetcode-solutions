class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int window = 0;
        int res = Integer.MAX_VALUE;
        int l = 0;
        

        for (int r=0; r < nums.length; r ++){
            window += nums[r];
            while(window >= target){
                res = Math.min(r -l +1, res);
                window -= nums[l];
                l += 1;
            }
        }
        if(res != Integer.MAX_VALUE){
            return res;
        } else{
            return 0;
        }
        
    }
}