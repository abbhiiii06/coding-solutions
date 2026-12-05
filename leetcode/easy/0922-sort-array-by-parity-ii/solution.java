class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int newarr[]=new int[nums.length];
        int i=0;
        int j=1;

        for(int z=0;z<nums.length;z++){
            if(nums[z]%2==0){
                newarr[i]=nums[z];
                i=i+2;
            }else{
                newarr[j]=nums[z];
                j=j+2;
            }
        }
        return newarr;
    }
}