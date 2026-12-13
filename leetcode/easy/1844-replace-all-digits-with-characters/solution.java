class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder(s);
        for(int i=0;i<s.length();i++){
            if(i%2!=0){
                char c=s.charAt(i-1);
                int n=s.charAt(i)-'0';
                char result=(char) (c+n);
                sb.setCharAt(i,result);
            }
        }
        return sb.toString();
    }
}