class Solution {
    public boolean isValid(String st) {
        Stack<Character> s=new Stack<>();
        for(char ch:st.toCharArray()){
            if(ch=='[' || ch=='{'|| ch=='('){
                s.push(ch);
            }else{
                if(s.isEmpty())return false;
                else if(ch=='}' && s.peek()!='{')return false;
                else if(ch==']' && s.peek()!='[')return false;
                else if(ch==')' && s.peek()!='(')return false;
                else s.pop();
            }
        }
        return s.isEmpty();
    }
}