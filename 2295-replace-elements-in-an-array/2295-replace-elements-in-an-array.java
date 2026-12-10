class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
       HashMap<Integer , Integer> map = new HashMap<>();


        for(int i = 0 ; i < nums.length; i++)
        {
            map.put(nums[i] , i);
        }
      for(int j = 0 ; j < operations.length; j++){

      
        int a = operations[j][0];
        int b = operations[j][1];
       
          int c = map.get(a);
          nums[c] = b;

          map.remove(a);
          map.put(b , c);

        }
      
        return  nums;
    }
}