class Solution {
    public int findCenter(int[][] edges) {
        Map<Integer, Integer> freq = new HashMap<>();
        int max=0;
        int maxElement = 0;
        for (int[] row : edges) {
            for (int num : row) {
                int count = freq.getOrDefault(num, 0) + 1;
                freq.put(num, count);
                if (count > max) {
                    max = count;
                    maxElement = num;
                }
            }
        }
        return maxElement;
    }
}