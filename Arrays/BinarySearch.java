// 704. Binary Search

class Solution {

    public int search(int[] nums, int target) {

        int s = 0;
        int e = nums.length-1;
        int m;
        while(s<=e){
            m=(s+e)/2;
            if(nums[m]==target) {
                return m;
            }
            if(target<nums[m]){
                e=m-1;
            }
            if(target>nums[m]){
                s=m+1;
            }
        }
        return -1; 
    }
}
