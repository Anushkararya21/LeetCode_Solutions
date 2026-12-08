class Solution {
    public boolean find132pattern(int[] nums) {
        Stack<Integer> stack = new Stack<>();
        int ans= Integer.MIN_VALUE;
        for (int i = nums.length - 1; i >= 0; i--) {
            if (nums[i] < ans) return true;
            while (!stack.isEmpty() && stack.peek() < nums[i]) {
                ans = stack.pop();
            }
            stack.push(nums[i]);
        }
        return false;
    }
}  