class Solution {
    public boolean hasDuplicate(int[] nums) {
        boolean check = false;
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        if(set.size()==nums.length) {
            return false;
        }
        else {
            return true;
        }
    }
}