class Solution {
    public boolean canJump(int[] nums) {
        int maxroute = 0;
        for(int i = 0 ; i < nums.length; i++)
        {
           
         if(i > maxroute){
                return false;
            }
                    maxroute = Math.max(maxroute , i + nums[i]);
        }

        return true;
    }
}