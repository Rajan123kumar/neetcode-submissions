class Solution {
    public boolean isPalindrome(String s) {
        String str = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        
        char[] ch = str.toCharArray();
        int i = 0;
        int n=ch.length-1;

       while (i < n) {
       if (ch[i] != ch[n]) {
        return false;
    }
  
    i++; 
    n--; 
}
return true;
        
    }
}
