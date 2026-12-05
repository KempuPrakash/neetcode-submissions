class Solution {
    public String minWindow(String s, String t) {
        int left=0;
        int start=0;
        int minLen=Integer.MAX_VALUE;
        Map<Character,Integer>map1=new HashMap<>();
        for(int i=0;i<t.length();i++)
        {
            char ch=t.charAt(i);
            map1.put(ch,map1.getOrDefault(ch,0)+1);
        }
        int op=0;
        Map<Character,Integer>map2=new HashMap<>();
        for(int right=0;right<s.length();right++)
        {
            char ch=s.charAt(right);
            map2.put(ch,map2.getOrDefault(ch,0)+1);
            if(map1.containsKey(ch) && map2.get(ch)<=map1.get(ch))
            {
                op++;
            }
            
            while(op==t.length())
            {
                char rch=s.charAt(left);
                int val=map2.get(rch);
                if(val-1==0)
                {
                    map2.remove(rch);
                }
                else{
                    map2.put(rch,val-1);
                }
                if(map1.containsKey(rch) && val-1<map1.get(rch))
                {
                    op--;
                }
                if(right-left+1<minLen)
                {
                    minLen=right-left+1;
                    start=left;
                }
                left++;
            }
            
        }
        return minLen==Integer.MAX_VALUE?"":s.substring(start,start+minLen);
    }
}
