class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;
        int max = Integer.MIN_VALUE;
        int range = 0;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            range = 0;
            max = Integer.MIN_VALUE;
            min = Integer.MAX_VALUE;
            for (int j = i; j < nums.length; j++) {
                if (max < nums[j]) {
                    max = nums[j];
                }
                if (min > nums[j]) {
                    min = nums[j];
                }
                range = max - min;
                sum += range;
            }
        }
        return sum;
    }
}