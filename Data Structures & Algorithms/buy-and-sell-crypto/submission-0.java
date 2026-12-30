class Solution {
    public int maxProfit(int[] prices) {
        int max  = 0 ; 
        int min = Integer.MAX_VALUE;
        for(int i = 0 ; i< prices.length;i++){
          int check = prices[i];
          if(check<min){
            min=check;
          }
          max = Math.max(check-min,max);
        }
        return max;        
    }
}
