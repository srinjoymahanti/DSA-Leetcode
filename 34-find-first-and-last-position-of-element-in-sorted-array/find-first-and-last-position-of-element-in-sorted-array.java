// class Solution {
//     public int[] searchRange(int[] nums, int target) {
//         int[] ans={-1,-1};
//         int lo=0;
//         int hi=nums.length;
//         while(lo<hi){
//             int mid=lo+(hi-lo)/2;
//             if(nums[mid]==target){
//                 hi=mid;
//                 ans[0]=mid;
//             }
//             else if(nums[mid]>target) hi=mid;
//             else lo=mid+1;
//         }
//         lo=0;hi=nums.length;
//         while(lo<hi){
//             int mid=lo+(hi-lo)/2;
//             if(nums[mid]==target){
//                 ans[1]=mid;
//                 lo=mid+1;
//             }
//             else if(nums[mid]<target) lo=mid+1;
//             else hi=mid;
//         }
//         return ans;
//     }
// }

class Solution {
    public int[] searchRange(int[] nums, int target) {
        int n=nums.length;
        int[] ans={-1,-1};
        int lo=0,hi=n-1;
        while(lo<=hi){
            int mid=lo+(hi-lo)/2;
            if(nums[mid]==target){
                if(mid>0 && nums[mid-1]==nums[mid]) hi=mid-1;
                else{
                    ans[0]=mid;
                    break;
                }
            }
            else if(nums[mid]<target) lo=mid+1;
            else hi=mid-1;
        }
        lo=0;hi=n-1;
        while(lo<=hi){
            int mid=lo+(hi-lo)/2;
            if(nums[mid]==target){
                if(mid<n-1 && nums[mid]==nums[mid+1]) lo=mid+1;
                else{
                    ans[1]=mid;
                    break;
                }
            }
            else if(nums[mid]<target) lo=mid+1;
            else hi=mid-1;
        }
        return ans;
    }
}