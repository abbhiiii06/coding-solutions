class Solution {
    public static int print(int n,int digit){
        int count=0;
        while(n>0){
            int let=n%10;
            if(let==digit){
                count++;
            }
            n=n/10;
        }
        return count;
    }
    public int countDigitOccurrences(int[] nums, int digit) {
        int sum=0;
        for(int i=0;i<nums.length;i++){
            int n=nums[i];
            sum+=print(n,digit);
        }
        return sum;
    }
}