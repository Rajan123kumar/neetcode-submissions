class Solution {
    public int[] twoSum(int[] nums, int target) {
      Map<Integer,Integer> resultset  = new HashMap<>();
  for (int i = 0; i < nums.length; i++) {
            resultset.put(nums[i], i);
        }
      for(int i = 0 ;i<nums.length;i++){
        int result = target - nums[i];
        if(resultset.containsKey(result)){
            
            
            int[] data = new int[]{i,resultset.get(result)};
           if(i==resultset.get(result)){
            continue;
           }
           return data;
        }
      }
        return new int[0] ;
      }  
    
}
