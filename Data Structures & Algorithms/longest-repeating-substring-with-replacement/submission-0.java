class Solution {
    public int characterReplacement(String s, int k) {
        int max=0;
        int left=0;
        int mf=Integer.MIN_VALUE;
        int start=0;
        Map<Character,Integer> map=new HashMap<>();
        for(int right=0;right<s.length();right++)
        {
            char ch=s.charAt(right);
            map.put(ch,map.getOrDefault(ch,0)+1);
            if(map.get(ch)>mf)
            {
                mf=map.get(ch);
            }

            while(right-left+1-mf>k)
            {
                int val=map.get(s.charAt(left));
                if(val-1==0)
                {
                    map.remove(s.charAt(left));
                }
                else{
                    map.put(s.charAt(left),val-1);
                }
                left++;
            }
            max=Math.max(max,right-left+1);
        }
        return max;
    }
}
