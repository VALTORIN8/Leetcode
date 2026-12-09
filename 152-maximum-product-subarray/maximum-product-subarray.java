class Solution {
    public int maxProduct(int[] nums) {
        int res = nums[0];
        int curMax = nums[0];
        int curMin = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int x = nums[i];
            int tempMax = curMax;

            curMax = Math.max(x, Math.max(curMax * x, curMin * x));
            curMin = Math.min(x, Math.min(tempMax * x, curMin * x));

            res = Math.max(res, curMax);
        }

        return res;
    }
}
