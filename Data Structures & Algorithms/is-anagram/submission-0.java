class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        HashMap<Character,Integer> map = new HashMap<>();
        HashMap<Character,Integer> m = new HashMap<>();
        for(int i = 0;i<s.length();i++ ){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
            m.put(t.charAt(i),m.getOrDefault(t.charAt(i),0)+1);
        }
        if(map.equals(m)){
            return true;
        }
        return false;

    }
}
