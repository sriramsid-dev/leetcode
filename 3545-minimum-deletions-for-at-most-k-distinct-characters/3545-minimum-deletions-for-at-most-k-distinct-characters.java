class Solution {
    public int minDeletion(String s, int k) {
        int[] f=new int[256];
        for(int i=0;i<s.length();i++)
        {
            f[s.charAt(i)]++;
        }
        int c = 0;
        for (int i = 0; i < 256; i++) {
            if (f[i] > 0) {
                c++;
            }
        }

        if (c <= k) {
            return 0;
        }

        Arrays.sort(f);
        int c1 = 0;
        int extra = c - k;
        for (int i = 0; i < 256 && extra > 0; i++) {
            if (f[i] > 0) {
                c1 += f[i];
                extra--;
            }
        }
        return c1;
    }
}