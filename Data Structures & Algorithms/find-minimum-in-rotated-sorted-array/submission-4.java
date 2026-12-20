class Solution {
    public int findMin(int[] nums) {
          int l=0, r=nums.length-1;

        while(l<r){
            int mid = l+(r-l)/2;

            if(nums[r]>nums[mid]){ //no == to worry as no's are unique and sorted.
                r = mid;
            }else{
                l=mid+1;
            }

        }
        return nums[l];
    }
}
