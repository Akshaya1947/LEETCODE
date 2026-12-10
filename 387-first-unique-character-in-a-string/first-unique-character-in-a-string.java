class Solution {
    public int firstUniqChar(String s) {
        int c=-1;
        HashMap<Character,Integer> hp= new HashMap<>();
        for(char ch:s.toCharArray()){
            hp.put(ch,hp.getOrDefault(ch,0)+1);
        }
        for(int i=0;i<s.length();i++){
            if(hp.get(s.charAt(i))==1){
                c=i;
                break;
            }
        }
        return c;
    }
}