class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int c=0;
        int[] f=new int[256];
        for(int i=0;i<stones.length();i++)
        {
            f[stones.charAt(i)]++;
        }
        for(int i=0;i<jewels.length();i++)
        {
            if(f[jewels.charAt(i)]>0)
            {
                c=c+f[jewels.charAt(i)];
                f[jewels.charAt(i)]=0;
            }
        }
        return c;
    }
}