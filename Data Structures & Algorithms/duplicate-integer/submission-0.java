class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> resultset = new HashSet<>();

        for(int i:nums){
            if(resultset.contains(i)){
                return true;
            }
            resultset.add(i);
            
        }
      return false;
    }
}
