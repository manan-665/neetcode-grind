class Solution {
    public int[] getConcatenation(int[] nums) {
        int numlen = nums.length;
        int[] ans = new int[2*numlen];
        for(int i=0;i<2;i++) {
            for(int j=0;j<numlen;j++) {
                ans[(i*numlen)+j]=nums[j];
            }
        }
        return ans;
    }
}