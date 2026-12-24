class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> map1 = new HashMap();
        HashMap<Character,Integer> map2 = new HashMap();
        for(char num:s.toCharArray()){
            map1.put(num,map1.getOrDefault(num,0)+1);


        }
        for(char num:t.toCharArray()){
            map2.put(num,map2.getOrDefault(num,0)+1);
        
        }
        if(map1.equals(map2)){
            return true;
        }
        return false;
        

    }
}
