class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) return 0;

        int[] sorted = Arrays.stream(nums).distinct().sorted().toArray();

        int max = 1, count = 1;
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i] - sorted[i - 1] == 1) {
                count++;
            } else {
                count = 1;
            }
            max = Math.max(max, count);
        }
        return max;
    }
}