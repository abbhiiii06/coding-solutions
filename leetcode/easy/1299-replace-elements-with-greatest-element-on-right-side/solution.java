class Solution {
    public int[] replaceElements(int[] arr) {
        int newarr[]=new int[arr.length];
        int max=-1;
        newarr[newarr.length-1]=max;
        int index=newarr.length-2;
        for(int i=arr.length-1;i>0;i--){
            if(arr[i]>max){
                max=arr[i];
                newarr[index]=max;
                index--;
            }else{
                newarr[index]=max;
                index--;
            }
        }
        return newarr;
    }
}