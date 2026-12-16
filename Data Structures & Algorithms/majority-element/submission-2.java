class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> numcnt = new HashMap<>();
        if(nums.length==1) {
            return nums[0];
        }
        for(int i=0;i<nums.length;i++) {
            if(numcnt.containsKey(nums[i])) {
                if(numcnt.get(nums[i])>=(nums.length/2)) {
                    return nums[i];
                }
                else {
                numcnt.put(nums[i],numcnt.get(nums[i])+1);
                }
            }
            else {
                numcnt.put(nums[i],1);
            }
        }
        return 0;
    }
}