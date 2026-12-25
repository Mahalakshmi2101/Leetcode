class Solution {
    public int minMergedInteger(int[] nums) {
        int min=Integer.MAX_VALUE;
        for(int i=0;i<nums.length-1;i+=2){
            String s1=String.valueOf(nums[i]);
            String s2=String.valueOf(nums[i+1]);
            String merged=s1+s2;
            int number=Integer.parseInt(merged);
            if(number<min){
            min=number;
        }
        }
        
        return min;
    }
}