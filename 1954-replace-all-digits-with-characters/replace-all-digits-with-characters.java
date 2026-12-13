class Solution {
    char shift(char c,int i){
        return (char)(c+i);
    }
    public String replaceDigits(String s) {
        char [] ch=s.toCharArray();//string is immutable so convert it into char array
        for(int i=0;i<ch.length;i++){
            if(i%2!=0){
               int  digit=ch[i]-'0';//to convert char 1 to integer 1;
                ch[i]=shift(s.charAt(i-1),digit);
            }
        }
        return new String(ch);
    }
}