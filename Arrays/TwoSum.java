// 167. Two Sum II - Input Array Is Sorted


class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int l= 0;
        int r = numbers.length-1;

        int[] res={-1,-1};

        while(l<r){
            if(numbers[l]+numbers[r]==target){
                res[0]=l+1;
                res[1]=r+1;
                return res;
            }else if(numbers[l]+numbers[r]<target){
                l++;
            }else {
                r--;
            }
        }

        return res;
        
    }
}
