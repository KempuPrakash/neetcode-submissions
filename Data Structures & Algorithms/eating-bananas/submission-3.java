class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left=1;//Integer.MAX_VALUE;
        int right=Integer.MIN_VALUE;
        for(int i=0;i<piles.length;i++)
        {
            //left=Math.min(left,piles[i]);
            right=Math.max(right,piles[i]);
        }

        while(left<right)
        {
            int mid=left+(right-left)/2;
            int sum=0;
            for(int i=0;i<piles.length;i++)
            {
                sum+=(piles[i]+mid-1)/mid;
            }

            if(sum<=h)
            {
                right=mid;
            }
            else{
                left=mid+1;
            }
        }
        return left;
    }
}
