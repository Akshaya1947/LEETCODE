class Solution {
    public int[] getConcatenation(int[] nums) {
        int []arr=new int[nums.length*2];
        arr= IntStream.concat(Arrays.stream(nums), Arrays.stream(nums)).toArray();
        return arr;
    }
}