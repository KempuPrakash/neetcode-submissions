class Solution {
    public boolean checkInclusion(String s1, String s2) {
        Map<Character,Integer>map1=new HashMap<>();
        Map<Character,Integer>map2=new HashMap<>();
        for(char ch:s1.toCharArray())
        {
            map1.put(ch,map1.getOrDefault(ch,0)+1);
        }
        int left=0;
        int op=0;
        for(int right=0;right<s2.length();right++)
        {
            char ch=s2.charAt(right);
            map2.put(ch,map2.getOrDefault(ch,0)+1);

            while(right-left+1>s1.length())
            {
                int val=map2.get(s2.charAt(left));
                if(val-1==0)
                {
                    map2.remove(s2.charAt(left));
                }
                else{
                    map2.put(s2.charAt(left),val-1);
                }
                left++;
            }

            if(map1.equals(map2))
            {
                return true;
            }
        }
        return false;
    }
}
