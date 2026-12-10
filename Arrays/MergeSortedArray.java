// 88. Merge Sorted Array
// Can make the code even simpler - Check It



class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i=m-1;
        int j=n-1;
        for(int ind=m+n-1;ind>=0;ind--){
            if(j<0){
                break;
            }
            if(i<0){
                nums1[ind]=nums2[j];
                j--;
                continue;
            }
            if(nums1[i]>nums2[j]){
                nums1[ind]=nums1[i];
                i--;
            }else {
                nums1[ind]=nums2[j];
                j--;
            }
        }
    }
}
