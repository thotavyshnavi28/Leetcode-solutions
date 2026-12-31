class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
      long val=(long)m*k;
        if(val>bloomDay.length)
        return -1;
        int mini=Integer.MAX_VALUE;
        int maxi=Integer.MIN_VALUE;
        for(int i=0;i<bloomDay.length;i++)
        {
           mini=Math.min(mini,bloomDay[i]);
           maxi=Math.max(maxi,bloomDay[i]);

        }
        int low=mini;
        int high=maxi;
        int ans=-1;
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            if(possible(bloomDay,mid,m,k))
            {
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
        
    }

    private boolean possible(int nums[],int day,int m,int k)
    {
        int cnt=0;
        int nb=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]<=day)
            {
                cnt++;
            }
            else{
                nb+=cnt/k;
                cnt=0;
            }
        }
        nb+=(cnt/k);
        return nb>=m;
        
    }
}