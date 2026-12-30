class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int maxi=claculatemax(piles);
        int low=1;
        int high=maxi;
        while(low<=high)
        {
            int mid=(low+high)/2;
            long totalh=calculatetotal(piles,mid);
            if(totalh<=h)
            {
                high=mid-1;
            }
            else
            {
                low=mid+1;
            }
        }
        return low;
        
    }
    private int claculatemax(int [] piles)
    {
        int maxi=Integer.MIN_VALUE;
        int n=piles.length;
        for(int i=0;i<n;i++)
        {
            maxi=Math.max(maxi,piles[i]);
        }
        return maxi;
    }
    private long calculatetotal(int [] piles,int hourly)
    {
        long totalh=0;
        int n=piles.length;
        for(int i=0;i<n;i++)
        {
            totalh+=Math.ceil((double)piles[i]/(double)hourly);

        }
        return totalh;
    }
}