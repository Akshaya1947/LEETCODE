// class Solution {
//     boolean ispali(String s,int i,int j){
//         while(i<j){
//             if(s.charAt(i)!=s.charAt(j)){
//                 return false;
//             }
//             i++;
//             j--;
//         }
//         return true;
//     }
//     public String shortestPalindrome(String s) {
//         int max=0;
//          String s1="";
//         for(int i=s.length();i>=0;i--){
//           if(ispali(s,0,i-1)){
//             max=i;
//             break;
//           }
//         }
//           StringBuilder sb=new StringBuilder(s.substring(max));
//          s1=sb.reverse().toString();
        
//         return s1+s;
//     }
// }
class Solution {
    public String shortestPalindrome(String s) {
        int n = s.length();
        String rev = new StringBuilder(s).reverse().toString();
        int max = 0;

        for (int i = n; i >= 0; i--) {
            // Replaces ispali(s, 0, i - 1) using Java's fast native memory check
            if (s.regionMatches(0, rev, n - i, i)) {
                max = i;
                break;
            }
        }

        StringBuilder sb = new StringBuilder(s.substring(max));
        String s1 = sb.reverse().toString();

        return s1 + s;
    }
}
