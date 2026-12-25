class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int num:nums){
            map.put(num ,map.getOrDefault(num,0)+1);
        }
        int [] arr  = new int[k];
        int i= 0 ;
        int curr = -1;
        while(i<k){
            int freq  = -1;
            for(Map.Entry<Integer,Integer> entry:map.entrySet()){
                if(entry.getValue()>freq){
                    curr  = entry.getKey();
                    freq  = entry.getValue();
                    
                }

            }
            arr[i]=curr;
            map.remove(curr);
            i++;

        }


        return arr;
            
        
        
    }
}
