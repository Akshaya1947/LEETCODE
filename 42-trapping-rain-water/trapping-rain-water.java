class Solution {
    public int trap(int[] height) {
        int []left = new int[height.length];//oru oru block ku we are finding the max of left and right side ,s o using array
        int [] right = new int[height.length];
        int max=-1;
        for(int i=0;i<height.length;i++){//finding the left side max
            if(height[i]>=max){
                max=height[i];
            }
            left[i]=max;
        }
        max=-1;
        for(int i=height.length-1;i>=0;i--){//finding the right side maximum
            if(height[i]>=max){
                max=height[i];
            }
            right[i]=max;
        }
        int total=0;
        for(int i=0;i<height.length;i++){//ipo oru oru block oda min size la tha water store aagum, so minimum; building melayum water store aagalam so subtracting height[i] 
            total+=Math.min(left[i],right[i])-height[i];
        }
        return total;
    }

}