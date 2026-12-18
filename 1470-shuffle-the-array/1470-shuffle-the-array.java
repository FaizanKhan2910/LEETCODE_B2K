class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] path = new int[nums.length];
        int j = 0;
        for(int i = 0 ; i < n ; i++){
            path[j++] = nums[i];
            path[j++] = nums[n + i];
        }

        return path;
    }
}