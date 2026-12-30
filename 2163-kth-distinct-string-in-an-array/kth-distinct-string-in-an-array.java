class Solution {
    public String kthDistinct(String[] arr, int k) {
        String ans="";
        int c=0;
        Map<String,Integer> hp= new LinkedHashMap<>();
        for(String a: arr){
            hp.put(a,hp.getOrDefault(a,0)+1);
        }
        for(Map.Entry<String,Integer> entry : hp.entrySet()){
            if(entry.getValue()==1){
                c++;
            }if (c==k) return entry.getKey();
        }
        return "";
    }
}