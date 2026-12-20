class Solution {
    public int search(int[] nums, int target) {


        //[7,8,1,2,3,4,5]
        /*
        * l=7,r=5,m=2,min =7
        * l=7,r=1,m=8,min=7
        * l=1,r=1,
        *
        * */

        //Binary Search Rule : RETURN MID
        int index = startingIndex(nums);

        int result = binarySearch(0,index-1,target,nums);
        
        if(result==-1){
            result = binarySearch(index,nums.length-1,target,nums);
        }
        return result;
    }


    int binarySearch(int l, int r, int target, int[] nums){

        if(l == -1 || r == -1){
            return -1;
        }
        //[1,2,3,4,5,6,7,8,9,10]
        /*
         * l=1,r=10,m=5,t=3
         * l=1,r=4,m=2,t=3
         * l=1,r=1,m=1
         * l

         */

        while(l<=r){
            int mid = l+(r-l)/2;
            if (target == nums[mid]) {
                return mid;
            }
            if(target>nums[mid]){
               l = mid+1;
            }else{
                r=mid-1;
            }
        }
        return -1;
    }


    int startingIndex(int[] nums){

        int l=0, r=nums.length-1;

        while(l<r){
            int mid = l+(r-l)/2;

            if(nums[r]>=nums[mid]){ //this means array is sorted.
                r = mid;
            }else{
                l=mid+1;
            }
        }
        return l;
    }
}
