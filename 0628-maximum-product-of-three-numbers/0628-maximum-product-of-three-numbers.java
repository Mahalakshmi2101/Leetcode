class Solution {
    public int maximumProduct(int[] nums) {
        int max=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){   
                for(int k=j+1;k<nums.length;k++){
                    Arrays.sort(nums);
                    int n=nums.length;
                    return Math.max(nums[0]*nums[1]*nums[n-1],nums[n-1]*nums[n-2]*nums[n-3]);
        }
    }
}
return max;
}}