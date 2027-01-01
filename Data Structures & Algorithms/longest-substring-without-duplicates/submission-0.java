class Solution {
    public int lengthOfLongestSubstring(String s) {
       
        int count  =0 ;
         char[] ch = s.toCharArray();
         for(int i = 0 ; i<ch.length;i++){
             HashSet<Character> set  = new HashSet<>();
            int a  = i;
            int temp = 0 ;
            while(a<ch.length){
                if(set.contains(ch[a])){
                    break;

                }
                set.add(ch[a]);
                temp++;
                a++;
            }
            count  = Math.max(temp,count);
         }
         return count++;
    }
}
