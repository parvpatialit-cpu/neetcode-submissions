class Solution {
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        int count = 1;
        if(nums.length==0){
            return  0;
        }
         int c = 1;
        for(int i = 1; i< nums.length; i++){
           
            if(nums[i]-1==nums[i-1]){
                c++;
                count= Math.max(count,c);

            }
            else if(nums[i-1]==nums[i]){
                continue;
                }else{
                c=1;
            }
            

        }
        return count;
    }
}
