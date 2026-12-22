class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer>hp= new HashMap<>();
        for(char ch:s.toCharArray()){
                hp.put(ch,hp.getOrDefault(ch,0)+1);
        }
        List<Integer> frequencies = new ArrayList<>(hp.values());
        Collections.sort(frequencies);

        int del = 0;
        int extrachar = hp.size() - k;
        for (int i = 0; i < extrachar; i++) {
            del += frequencies.get(i);
        }

        return del;
    }
}