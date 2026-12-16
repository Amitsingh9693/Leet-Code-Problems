class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;
        int[] pre = new int[n];
        int[] suff = new int[n];
        Arrays.fill(pre, 1);
        Arrays.fill(suff, 1);
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                pre[i] = pre[i - 1] + 1;
            }
        }
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                suff[i] = suff[i + 1] + 1;
            }
        }
        int max = 1;
        for (int i = 0; i < n; i++) {
            int left = (i > 0) ? pre[i - 1] : 0;
            int right = (i < n - 1) ? suff[i + 1] : 0;
            max = Math.max(max, left + 1);
            max = Math.max(max, right + 1);
            if (i > 0 && i < n - 1 &&
                nums[i - 1] <= nums[i + 1]) {
                max = Math.max(max, left + 1 + right);
            }
        }
        return max;
    }
}