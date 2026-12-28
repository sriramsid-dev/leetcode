class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> l=new ArrayList<>();
        char[] k=p.toCharArray();
        Arrays.sort(k);
        p=new String(k);
        for(int i=0;i<=s.length()-p.length();i++)
        {
            String sub=s.substring(i,i+p.length());
            char[] t=sub.toCharArray();
            Arrays.sort(t);
            String str=new String(t);
            if(str.equals(p))
            {
                l.add(i);
            }
        }
        return l;
    }
}