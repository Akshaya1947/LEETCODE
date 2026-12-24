class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer>hp = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            hp.put(nums[i],hp.getOrDefault(nums[i],0)+1);
        }
        List<Integer> a= new ArrayList<>(hp.keySet());
        Collections.sort(a, (x, y) -> hp.get(y) - hp.get(x));
        int []arr= new int[k];
        for(int i=0;i<k;i++){
            arr[i]=a.get(i);
        }
        return arr;

    }
}