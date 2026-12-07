class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> existingNumbers = new HashSet<>();

        for (int i : nums)
            existingNumbers.add(i);

        int count = 0;
        int currentStart = 0;
        int maxCount = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i == 0 || !existingNumbers.contains(nums[i] - 1)) {
                currentStart = nums[i];
                while (existingNumbers.contains(currentStart++))
                    count++;
            }

            if (count > maxCount)
                maxCount = count;
            
            count = 0;
        }

        return maxCount;
    }
}
