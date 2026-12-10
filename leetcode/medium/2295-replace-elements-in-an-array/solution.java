class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int num[]:operations){
            int old=num[0];
            int newv=num[1];
            int index=map.get(old);
            nums[index]=newv;
            map.remove(old);
            map.put(newv,index);
        }
        return nums;
    }
}