class Solution {
    public boolean repeatedSubstringPattern(String s) {
        String s1=s+s;
        s1=s1.substring(1,s1.length()-1);
        if(s1.contains(s)){
            return true;
        }
        return false;
    }
}