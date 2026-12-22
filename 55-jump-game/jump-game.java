class Solution {
    public boolean canJump(int[] nums) {
        if (nums.length <= 1) return true;
        int max = 0;
        int in = 0;
        for (int i =0; i<nums.length;i=in) {
            if (nums[i] == 0) return false;
            if (i + nums[i] >= nums.length - 1) return true;
            max = -1;
            for (int j =i + 1; j <= i + nums[i] && j < nums.length; j++) {
                if (j + nums[j] >= max) {
                    max = j + nums[j];
                    in = j;
                }
            }
            if (max <= i) return false;
            if (in >= nums.length - 1) return true;
        }
        return false;
    }
}
