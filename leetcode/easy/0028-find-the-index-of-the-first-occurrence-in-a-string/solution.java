class Solution {
    public int strStr(String haystack, String needle) {
        int element=-1;
        List<Integer>list=new ArrayList<>();
        int n=needle.length();
        for(int i=0;i<=haystack.length()-n;i++){
            String c=haystack.substring(i,i+n);
            if(c.equals(needle)){
                list.add(i);
            }
        }
        if(!list.isEmpty()){
            element=list.getFirst();
        }
        return element;
    }
}