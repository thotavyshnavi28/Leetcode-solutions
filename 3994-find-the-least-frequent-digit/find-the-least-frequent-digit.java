class Solution {
    public int getLeastFrequentDigit(int n) {
        int[] freq=new int[10];
        int min=-1;
        int minfr=Integer.MAX_VALUE;
        while(n!=0)
        {
            freq[n%10]++;
            n=n/10;

        }
        for(int i=0;i<10;i++)
        {
            if(freq[i]!=0&&freq[i]<minfr)
            {
              minfr=freq[i];
              min=i;
            }
        }
        return min;

    }
}