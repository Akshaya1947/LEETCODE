class Solution {
    public boolean canAliceWin(int n) {
        int remove=10;
        boolean alice=true;//alice tha epavumae game ah start panuva so initailaly true
        
            while(n>=remove && remove >0){//after one iteration alice turn false which means its bob turn, when the loop get fails, check if it is alice turn or not by checking the alice value if it is true which means its alice turn 
                n-=remove;
                remove--;
                alice=!alice;   
            }
            
        if(alice){
            return false;
        }else
            return true;
        
    }
}