class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        HashMap<String,List<String>> map = new HashMap<>();

        for(int i = 0; i<strs.length;i++){
             char[] t =strs[i].toCharArray();
             Arrays.sort(t);
             String a  = new String(t);
             if(!map.containsKey(a)){
                map.put(a,new ArrayList<>());

             }
             map.get(a).add(strs[i]);

        }
        

     return new ArrayList<>(map.values()) ;      
    }
}
