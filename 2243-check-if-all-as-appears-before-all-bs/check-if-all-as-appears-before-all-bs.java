class Solution {
    public boolean checkString(String s) {
        boolean seen_b=false;
        for (char ch:s.toCharArray()){
            if(ch=='b'){
                seen_b=true;
            }
            if(ch=='a'&&seen_b==true){
                return false;
            }

        }
        return true;
    }
}