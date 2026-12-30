class Solution {
    private long atMost(int[] nums,int k ){
        int left=0;
        long max=0;
        long sum=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int right=0;right<nums.length;right++){
            map.put(nums[right],map.getOrDefault(nums[right],0)+1);
            sum+=nums[right];
            while(map.get(nums[right])>1 || right-left+1>k){
                map.put(nums[left],map.get(nums[left])-1);
                if(map.get(nums[left])==0){
                    map.remove(nums[left]);
                }
                sum-=nums[left];
                left++;
            }
            if(right-left+1==k) max=Math.max(max,sum);
        }
        return max;
    }
    public long maximumSubarraySum(int[] nums, int k) {
        return atMost(nums,k);
    }
}