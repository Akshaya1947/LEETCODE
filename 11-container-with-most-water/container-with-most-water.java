class Solution {
    public int maxArea(int[] height) {
        int i=0,j=height.length-1,max=0;
        while(i<j){
            int curr = Math.min(height[i],height[j])*(j-i);//min ah find panni athula evalo fill pana mudoyum (i mean evalo space iruku naduvula nu pakurom) athuku tha j-i
            max=Math.max(curr,max);
            if(height[i]<height[j])i++;
            else j--;
        }
        return max;
    }
}