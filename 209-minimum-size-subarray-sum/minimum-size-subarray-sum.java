class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int ptr1 = 0;
        int ptr2 = 0;
        int len = 0;
        int maxi = Integer.MAX_VALUE;
        int n = nums.length;
        int currSum = 0;
        while (ptr1 < n) {
            currSum += nums[ptr1];
            len++;
            if (currSum > target) {
                maxi = Math.min(maxi, ptr1 - ptr2 + 1);
                while (currSum > target) {
                    len--;
                    currSum -= nums[ptr2];
                    ptr2++;
                    if (currSum >= target)
                        maxi = Math.min(ptr1 - ptr2 + 1, maxi);
                }
                // if (currSum == target)
                //     maxi = Math.min(ptr1 - ptr2 + 1, maxi);
            }
            if (currSum == target)
                maxi = Math.min(ptr1 - ptr2 + 1, maxi);
            ptr1++;

        }
        return maxi == Integer.MAX_VALUE ? 0 : maxi;

    }
}