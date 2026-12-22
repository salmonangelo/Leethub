class Solution {
    public int minMoves(int[] nums) {
        int max_num = 0;
        for(int i = 0; i< nums.length ; i++){
            if(max_num < nums[i]){
                max_num = nums[i];
            }
        }
        int ans = 0;
        for(int i = 0; i < nums.length; i++){
            ans += (max_num - nums[i]);
        }
        return ans;
    }
}