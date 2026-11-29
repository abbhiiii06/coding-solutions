class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer>se=new HashSet();
        int a=-1;
        se.addAll(Arrays.stream(nums).boxed().toList());
        for(int i:se){
            int temp=i;
            int let=0,rev=0;
            while(temp>0){
                let=temp%10;
                rev=rev*10+let;
                temp=temp/10;
            }
            if(!se.contains(rev)){
                a=i;
                break;
            }
        }
        return a;
    }
}