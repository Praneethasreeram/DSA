class Solution {
    public int strStr(String haystack, String needle) {
        int l=0;
        int r=needle.length()-1;
        int res=-1;
        while(l<=r && r<haystack.length())
        {
            String sub=haystack.substring(l,r+1);
            if(sub.equals(needle))
            {
                res=l;
                break;
            }
            else
            {
                l++;
                r++;
            }

        }
        return res;
    }
}