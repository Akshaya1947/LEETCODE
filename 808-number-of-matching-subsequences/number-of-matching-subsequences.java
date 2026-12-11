// class Solution {
//     public int numMatchingSubseq(String s, String[] words) {
//         int c=0;
//         for(int i=0;i<words.length;i++){
//             String word = words[i];
//             int k=0,j=0;
//             while(k<s.length() && j<word.length()){
//                 if(s.charAt(k)==word.charAt(j)){
//                     j++;
//                 }
//                 k++;
//             }
//             if(j==word.length()){
//                 c+=1;
//             }
//         }
//         return c;
//     }
// }

class Solution {
    public int numMatchingSubseq(String s, String[] words) {
        int c=0;
        HashMap<String, Integer> map = new HashMap<>();
        for(String s1 : words){
            map.put(s1,map.getOrDefault(s1,0)+1);
        }
        for(String s2 : map.keySet()){
            int i=0,j=0;
            while(i<s.length() && j<s2.length()){
                if(s.charAt(i)==s2.charAt(j)){
                    j++;
                }
                i++;
            }
            if(j==s2.length()){
                c+=map.get(s2);
            }
        }
        return c;
    }
}