class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        int count = 0;
        int sub = 0;
        for (int i = 0; i < arr1.length; i++) {
            sub = Integer.MAX_VALUE;
            for (int j = 0; j < arr2.length; j++) {
                int diff = Math.abs(arr1[i] - arr2[j]);//difference find panni min distance ah sub la store panran, because nearest value gives the minimum distance
                if (diff < sub) {
                    sub = diff;
                }
            }
            if (sub > d) {
                count++;
            }
        }
        return count;
    }
}