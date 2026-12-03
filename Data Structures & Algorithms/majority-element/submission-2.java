class Solution {
    public int majorityElement(int[] nums) {
        int count = 0;
        int majorElement = nums[0];
        for (int i = 0; i < nums.length; i++) {
            if (count == 0)
                majorElement = nums[i];

            if (nums[i] == majorElement)
                count++;
            else
                count--;
        }
        return majorElement;
    }
}