class Solution {
    public boolean isAnagram(String s, String t) {
     char[] As = s.toCharArray();
      char[] As1 = t.toCharArray();

      Arrays.sort(As);
      Arrays.sort(As1);

      if(As.length != As1.length){
        return false;
      }
     for(int i =0; i<As.length;i++){
        if(As[i] != As1[i]){
            return false;

        }
     }
     return true;
    }
}
