class Solution {
    static boolean isValidAnswer(int nums[], int k, int mid) {
        int scount = 1;
        int pages = 0;
        for (int i = 0; i < nums.length; i++) {
            if (pages + nums[i] <= mid) {
                pages += nums[i];
            } else {
                scount++;
                if (scount > k || nums[i] > mid) {
                    return false;
                } else {
                    pages = nums[i];
                }
            }
        }
        return true;
    }

    public int splitArray(int[] nums, int k) {
        int start = 0;
        int end = 0;
        
        for (int i = 0; i < nums.length; i++) {
            start = Math.max(start, nums[i]);
            end += nums[i];
        }

        int ans = -1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (isValidAnswer(nums, k, mid)) {
                ans = mid;
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return ans;
    }
}
