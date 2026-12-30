class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer>map=new LinkedHashMap<>();
        for(String num:arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int count=0;
        String val;
        for(Map.Entry<String,Integer>entry:map.entrySet()){
            if(entry.getValue()==1){
                count++;
            }
            if(count==k){
                val=entry.getKey();
                return val;
            }
        }
        return "";
    }
}