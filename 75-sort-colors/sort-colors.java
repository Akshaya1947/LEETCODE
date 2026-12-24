class Solution {
    public void sortColors(int[] nums) {
    //     int low = 0;
    //     int mid = 0;
    //     int high = nums.length - 1;

    //     while (mid <= high) {
    //         if (nums[mid] == 0) {
    //             swap(nums, low, mid);
    //             low++;
    //             mid++;
    //         } else if (nums[mid] == 1) {
    //             mid++;
    //         } else { // nums[mid] == 2
    //             swap(nums, mid, high);
    //             high--;
    //         }
    //     }
    // }

    // private void swap(int[] nums, int i, int j) {
    //     int temp = nums[i];
    //     nums[i] = nums[j];
    //     nums[j] = temp;


        int l=0,r=nums.length-1;
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]>nums[j]){
                    int temp=nums[i];
                    nums[i]=nums[j];
                    nums[j]=temp;
                }
            }
        }
    }
}