class Solution {
    public int[] productExceptSelf(int[] nums) {
        int countZeros = 0;
        int totalProduct = 1;
        int[] answer = new int[nums.length];

        for (int number : nums) {
            if (number != 0)
                totalProduct *= number;
            else
                countZeros++;
        }

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0)
                answer[i] = (countZeros > 1) ? 0 : totalProduct;
            else
                answer[i] = (countZeros > 0) ? 0 : totalProduct / nums[i];
        }

        return answer;
    }
}  
