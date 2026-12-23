class Solution {
    public int maxSubarraySum(int[] arr, int k) {
        // Code here
        int windowsum=0;
        for(int i=0;i<k;i++){
            windowsum+=arr[i];
        }
        int max=windowsum;
        for(int i=k;i<arr.length;i++){
            windowsum+=arr[i]-arr[i-k];
            max=Math.max(windowsum,max);
        }
        return max;
    }
}