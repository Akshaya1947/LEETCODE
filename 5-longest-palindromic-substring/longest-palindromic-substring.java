// class Solution{  ///time complexity
//      public String longestPalindrome(String s){
//         String res="";
//         for(int i=0;i<s.length();i++){
//             for(int j=i;j<s.length();j++){
//                 String s1=s.substring(i,j+1);
//                 StringBuilder sb=new StringBuilder(s1);
//                 String s2=sb.reverse().toString();
//                 if(s1.equals(s2)){
//                     if(s1.length()>res.length()){
//                         res=s1;
//                     }
//                 }
//             }
//         }
//         return res;
//      }
// }



class Solution {
    boolean ispali(String s,int i,int j){
        while(i<j){
        if(s.charAt(i)!=s.charAt(j)){
            return false;
        }
        i++;
        j--;
        }
        return true;
    }
    public String longestPalindrome(String s) {
        String res="";
        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
               if( ispali(s,i,j)){
                     if(j-i+1>res.length()){
                        res=s.substring(i,j+1);
                     }
               }
                
            }
        }
        return res;
    }
}