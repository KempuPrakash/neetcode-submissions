class Solution {
    public int trap(int[] height) {
        int n=height.length;
        int front[]=new int[n];
        int back[]=new int[n];
        int frontmax=Integer.MIN_VALUE;
        int backmax=Integer.MIN_VALUE;
        for(int i=0;i<n;i++)
        {
            frontmax=Math.max(frontmax,height[i]);
            front[i]=frontmax;
        }
        for(int i=n-1;i>=0;i--)
        {
            backmax=Math.max(backmax,height[i]);
            back[i]=backmax;
        }

        int count=0;
        for(int i=0;i<n;i++)
        {
            int min=Math.min(front[i],back[i]);
            count+=min-height[i];
        }
        return count;
    }
}
