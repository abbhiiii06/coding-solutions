class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
       boolean a=false;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int right=0;right<nums.length;right++){
            if(map.containsKey(nums[right])){
                int ab=map.get(nums[right]);
                if(right-ab<=k){
                    a=true;
                    break;
                }
            }
            map.put(nums[right],right);
        }

       return a;
    }
}