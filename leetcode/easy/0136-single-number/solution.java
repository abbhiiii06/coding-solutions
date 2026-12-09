class Solution {
    public int singleNumber(int[] nums) {
      int singlnum=0;
      for(int i=0;i<nums.length;i++){
        singlnum^=nums[i];
      }
      return singlnum;
    }
}