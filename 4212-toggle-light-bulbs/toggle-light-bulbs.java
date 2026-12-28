class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean []b=new boolean[101];
        for(int s: bulbs){
            b[s]=!b[s];
        }
        List<Integer> res= new ArrayList<>();
        for(int i=1;i<101;i++){
               if(b[i])res.add(i);
        }
        return res;
    }
}