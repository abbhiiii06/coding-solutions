class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int n=nums.length;
        int sum=nums[0]+nums[1]+nums[2];
        for(int i=0;i<n-2;i++){
            if(i>0 && nums[i]==nums[i-1]) continue;
            int j=i+1;
            int k=n-1;
            while(j<k){
                int cursum=nums[i]+nums[j]+nums[k];
                if(cursum==target){
                    return cursum;
                }
                if(Math.abs(target-cursum)<Math.abs(target-sum)){
                    sum=cursum;
                }
                if(cursum<target){
                    j++;
                }else{
                    k--;
                }
            }
        }
        return sum;
    }
}