class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> numbers = new HashMap<>();
        int[] ans = new int[2];
        for(int i=0;i<nums.length;i++) {
            int diff = target - nums[i];
            if(numbers.containsKey(diff)) {
                ans[0] = numbers.get(diff);
                ans[1] = i;
                break;
            }
            else {
                numbers.put(nums[i],i);
            }
        }

        return ans;
    }
}
