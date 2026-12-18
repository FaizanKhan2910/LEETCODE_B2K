class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] ans = new int[nums.length + nums.length];
int i = 0; int j = nums.length;
       while( i < ans.length)
       {
        ans[i] = nums[i % j];
        i++;

       
       }

       return ans;
    }
}