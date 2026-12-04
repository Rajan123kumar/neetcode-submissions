class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        Map<String,List<String>> map = new HashMap<>();
        for( String s:strs) {
            char[] arr = s.toCharArray();
            Arrays.sort(arr);
            String str1 = new String(arr);
            map.putIfAbsent(str1, new ArrayList<>());
            map.get(str1).add(s);
        }
        return new ArrayList<>(map.values());
    }
}
