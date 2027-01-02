class Solution {
    public int secondHighest(String s) {
        int max=-1,smax=max;
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)>='0'&&s.charAt(i)<='9')
            {
                if(max<s.charAt(i))
                {
                    smax=max;
                    max=s.charAt(i);
                }
                else if(smax<s.charAt(i)&&s.charAt(i)<max)
                {
                    smax=s.charAt(i);
                }
            }
        }
        if(smax==-1)return smax;
        return smax-'0';
    }
}