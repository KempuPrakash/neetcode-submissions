class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int res[]=new int[nums.length-k+1];
        int left=0;
        int re=0;
        Deque<Integer> dq=new ArrayDeque<>();
        for(int i=0;i<k;i++)
        {
            while(!dq.isEmpty() && nums[dq.peekLast()]<nums[i])
            {
                dq.removeLast();
            }
            
            dq.addLast(i);
        }
        res[re]=nums[dq.peekFirst()];
        re++;
        for(int right=k;right<nums.length;right++)
        {
            if(!dq.isEmpty() && dq.peekFirst()==left)
            {
                dq.removeFirst();
            }
            while(!dq.isEmpty() && nums[dq.peekLast()]<nums[right])
            {
                dq.removeLast();
            }
            dq.addLast(right);
            res[re]=nums[dq.peekFirst()];
            re++;
            left++;

        }
        return res;
    }
}
