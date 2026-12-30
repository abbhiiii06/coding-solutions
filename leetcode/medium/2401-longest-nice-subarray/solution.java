class Solution {
    public int longestNiceSubarray(int[] nums) {
        int max=0;
        for(int i=0;i<nums.length;i++){
            int curr=nums[i];
            for(int j=i+1;j<nums.length;j++){
                int an=curr&nums[j];
                if(an==0){
                    curr |=nums[j];
                    max=Math.max(max,j-i+1);
                }else{
                    break;
                }
            }
        }
        if(max==0) return 1;
        return max;
    }
}