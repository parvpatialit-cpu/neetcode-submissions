class Solution {
    public int[] getConcatenation(int[] nums) {
        int a  = 2*nums.length;
        int[] arr= new int[a];
        int  n = nums.length;
        // pehle hum ek loop chlayengbge jo chlega double aur hum krenge put array ko aur jbh length poori ho jaayegi toh hum mod n lageynge ujsse vo direct usi mai pahionch jaayega tjo hume chahiye .
        for(int i  = 0 ; i< a ; i++){
            arr[i]=nums[i%n];

        }
        return arr;
    }
}