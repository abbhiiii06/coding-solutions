class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer>se=new HashSet<>();
        int j=0;
        while(j<nums2.length){
            for(int i=0;i<nums1.length;i++){
                if(nums1[i]==nums2[j]){
                    se.add(nums2[j]);
                }
            }
            j++;
        }
        int k=0;
        int newarr[]=new int[se.size()];
        for(int n:se){
            newarr[k]=n;
            k++;
        }
        return newarr;
    }
}