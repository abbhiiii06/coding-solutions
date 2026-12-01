class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int windowsum=0;
        if(nums.length<=1 && k==1){
            double n=nums[k-1];
            return n;
        }
        for(int i=0;i<k;i++){
            windowsum+=nums[i];
        }
        int max=windowsum;
        for(int j=k;j<nums.length;j++){
            windowsum+=nums[j]-nums[j-k];
               max=Math.max(windowsum,max);
        }
        return (double) max/k;
    }
}