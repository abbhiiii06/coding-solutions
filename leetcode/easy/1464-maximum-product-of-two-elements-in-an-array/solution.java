class Solution {
    public int maxProduct(int[] nums) {
       Arrays.sort(nums);
       int max=nums[nums.length-1];
       int secmax=nums[nums.length-2];
       return (secmax-1)*(max-1);
    }
}