class Solution {
    public void sortColors(int[] nums) {
        int midIndex = 0;
        int temp;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                temp = nums[i];
                nums[i] = nums[midIndex];
                nums[midIndex++] = temp;
            }
        }

        for (int i = midIndex; i < nums.length; i++) {
            if (nums[i] == 1) {
                temp = nums[i];
                nums[i] = nums[midIndex];
                nums[midIndex++] = temp;
            }
        }
    }
}