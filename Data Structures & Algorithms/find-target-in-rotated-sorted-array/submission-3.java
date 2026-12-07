class Solution {
    public int search(int[] nums, int target) {
        int n=nums.length;
        if(n==0){
            return -1;
        }
        int pivot=findPivot(nums,n);
        int index=binarySearch(0,pivot-1,nums,target);
        if(index!=-1){
            return index;
        }
        return binarySearch(pivot,n-1,nums,target);}}
        public int findPivot(int[] nums,int n){
        int left=0;
        int right=n-1;
        while(left<right){
            int mid=(left+right)/2;
            if(nums[mid]>nums[right]){
                left=mid+1;
            }
            else{
                right=mid;
            }
        }
        return right;
    }
    public int binarySearch(int left,int right,int[]nums,int target){
        while(left<=right){
            int mid=(left+right)/2;
            if(nums[mid]==target){
                return mid;
            }
            if(nums[mid]<target){
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }
        return -1;
    }


