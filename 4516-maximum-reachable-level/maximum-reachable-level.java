class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
         int ans = x;
    while(t > 0) {
        if(ans < 70) t -= fastRate;
        else t -= slowRate;
        if(t < 0 || ans == 100) break;
        ans++;
    }
    return ans;
    }
}