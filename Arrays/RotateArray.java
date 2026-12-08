// 189. Rotate Array

class Solution {
    public void rotate(int[] nums, int k) {
        if(k>nums.length){
            k=k%nums.length;
        }
        if(k==0){
            return;
        }
        int[] arr = new int[k];
        int t=0;
        for(int i=nums.length-k; i<nums.length; i++){
            arr[t]=nums[i];
            t++;
        }

        int s=nums.length-k-1;
        int e=nums.length-1;

        while(s>=0){
            nums[e]=nums[s];
            s--;
            e--;
        }

        for(int j=0;j<k;j++){
            nums[j]=arr[j];
        }


        // return nums;
        
    }
}
