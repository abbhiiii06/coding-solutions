class Solution {
    public boolean judgeSquareSum(int c) {
        boolean a=false;
        long left=0;
        long right=(int)Math.sqrt(c);
        while(left<=right){
            long sum=(left*left)+(right*right);
            if(sum==c){
                a=true;
                break;
            }else if(sum<c){
                left++;
            }else{
                right--;
            }
        }
        return a;
    }
}