class Solution {
    public int countSubstrings(String s) {
        int count=0;
        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
                String s1 = s.substring(i,j+1);
                StringBuilder sb = new StringBuilder(s1);
                String s2=sb.reverse().toString();
                if(s1.equals(s2)){
                    count++;
                }
            }
        }
        return count;
    }
}