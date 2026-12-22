class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int n=nums.length;
        int prefixsum=0;
        map.put(0,-1);
        for(int i=0;i<nums.length;i++){
            prefixsum+=nums[i];
            int rem=prefixsum%k;
            if(map.containsKey(rem)){
                int m=i-map.get(rem);
                if(m>=2) return true;
            }else{
                map.put(rem,i);
            }
        }
        return false;
    }
}