// 912. Sort an Array
// Check the buffer approach too

class Solution {
    public int[] sort(int[] arr1,int arr2[]){
        int[] res =new int[arr1.length + arr2.length];
        int i=0;
        int j=0;
        for(int ind=0;ind<res.length;ind++){

            if(j>=arr2.length){
                res[ind]=arr1[i];
                i++;
                continue;
            }
            if(i>=arr1.length){
                res[ind]=arr2[j];
                j++;
                continue;
            }
            if(arr1[i]<arr2[j]){ 
                res[ind]=arr1[i];
                i++;
            }else {
                res[ind]=arr2[j];
                j++;
            }
        }
        return res;
    }
    public int[] sortArray(int[] nums) {
        if(nums.length<=1){
            return nums;
        }
        int i = 0;
        int e = nums.length-1;
        int mid = i + (e-i)/2;
        int[] right = Arrays.copyOfRange(nums, i, mid+1);
        right = sortArray(right);
        int[] left = Arrays.copyOfRange(nums,mid+1,nums.length);
        left = sortArray(left);
        return sort(right, left);
    }
}
