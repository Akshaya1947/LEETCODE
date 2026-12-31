class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> hp=  new HashMap<>();
        int ans=0;
        for(int [] row:edges){
            for(int i: row){
                hp.put(i,hp.getOrDefault(i,0)+1);
            }
        }
        for(Map.Entry<Integer,Integer> e:hp.entrySet()){
            int a=e.getValue();
            if(a>1){
                ans=e.getKey();
                break;
            }else continue;
        }
        return ans;
    }
}