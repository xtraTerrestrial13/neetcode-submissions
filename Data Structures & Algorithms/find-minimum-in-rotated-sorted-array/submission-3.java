class Solution {
    public int findMin(int[] nums) {
        
        int left = 0, right = nums.length - 1;
        //since it's sorted and its there, we need to find the starting or end of this array.
        // if starting point : low>high (it's rotated)
        // we keep find the min in the subarray

        int result = nums[0];


        while (left <= right) {
            //this means array sorted
            if (nums[left] <= nums[right]) {
                result = Math.min(nums[left], result);
                break;
            }

            int mid = left + (right - left) / 2;
            result = Math.min(result, nums[mid]);
            if (nums[mid] >= nums[left]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }


        }

        return result;
    }
}
