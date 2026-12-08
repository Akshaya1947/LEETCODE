
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long suma = 0;
        long sumb = 0;
        long min = Long.MAX_VALUE;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            suma += nums[i];
        }
        sumb = suma;
        suma = 0;
        for (int i = 0; i < n; i++) {
            suma += nums[i];
            sumb -= nums[i];
            int Ava = (int)(suma / (i + 1));
            int Avb = 0;
            if (i != n - 1) {
                Avb = (int)(sumb / (n - i - 1));
            }
            long diff = Math.abs(Ava - Avb);
            if (diff < min) {
                ans = i;
            }
            min = Math.min(min, diff);
        }

        return ans;
    }
}
