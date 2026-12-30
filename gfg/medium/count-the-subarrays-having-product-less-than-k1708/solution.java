class Solution {
    public int countSubarray(int[] arr, int k) {
        // code here
        if(k<=1) return 0;
        int left=0;
        int count=0;
        int pro=1;
        for(int right=0;right<arr.length;right++){
            pro*=arr[right];
            while(pro>=k){
                pro/=arr[left];
                left++;
            }
            count+=right-left+1;
        }
        return count;
    }
}