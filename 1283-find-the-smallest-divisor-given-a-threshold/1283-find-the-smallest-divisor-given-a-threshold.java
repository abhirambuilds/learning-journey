class Solution {
    public int smallestDivisor(int[] nums, int limit) {
       int high=nums[0];
       for(int num:nums){
        high=Math.max(high,num);
       }
       int low=1;
       int ans=-1;
       while(low<=high){
        int mid=low+(high-low)/2;
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=Math.ceil((double)nums[i]/mid);
            if(sum>limit) break;
        }
        if(sum<=limit)
        {   ans=mid;
            high=mid-1;
        }
        else if(sum>limit) low=mid+1;
       }
       return ans;
    }
}