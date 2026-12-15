class Solution {
    public String longestCommonPrefix(String[] strs) {
        String lcs = "";
        int count = 0;
        String first = strs[0];
        int min=1000;
        for(int i=0;i<strs.length;i++) {
            int len = strs[i].length();
            if(len<min) {
                min = len;
            }
        }
        boolean check = true;
        for(int i=0;i<min;i++) {
            char cur1 = first.charAt(i);
            for(int j=1;j<strs.length;j++) {
                String sec = strs[j];
                char cur2 = sec.charAt(i);
                if(cur1!=cur2) {
                    check = false;
                    break;
                }
            }
            if(check) {
                lcs = lcs+cur1;
            }
        }
        return lcs;
    }
}