import java.util.*;

class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        Set<Integer> set = new HashSet<>();
        for (int n : nums) set.add(n);
        int best = 0;
        for (int n : set) {
            if (n == Integer.MIN_VALUE || !set.contains(n - 1)) {
                int curr = n, streak = 1;
                while (curr < Integer.MAX_VALUE && set.contains(curr + 1)) {
                    curr++;
                    streak++;
                }
                best = Math.max(best, streak);
            }
        }
        return best;
    }
}