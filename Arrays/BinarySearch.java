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


/*
Its is a recursive approach
First approach is good comapring with this
Because it take O(N) space complexity in call stack

*/


// class Main {


//     static int BinarySearch(int[] arr, int target, int s, int e){

//         int m = s+((e-s)/2);

//         if(s>e){
//             return -1;
//         }

//         if(target<arr[m]){
//             return BinarySearch(arr,target,s,m-1);
//         }else if(target>arr[m]){
//             return BinarySearch(arr,target,m+1,e);
//         }else if(target == arr[m]){
//             return m;
//         }

//         return -1;
        
//     }
    
//     public static void main(String[] args) {

//         int[] arr = {-1,0,3,5,8,10};

//         int target = 20;

//         int s = 0;

//         int e = arr.length-1;

//         int result = BinarySearch(arr,target,s,e);
//         System.out.println(result);
//     }
// }
