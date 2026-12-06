class Solution {
    public int[] sortArray(int[] nums) {
        quickSort(0, nums.length - 1, nums);

        return nums;
    }

    public int getPivot(int start, int end, int[] nums) {
        int mid = (start + end) / 2;
        int temp = 0;
        if (nums[start] > nums[mid]) {
            temp = nums[start];
            nums[start] = nums[mid];
            nums[mid] = temp;
        }
        if (nums[start] > nums[end]) {
            temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
        }
        return nums[end];
    }

    public int partition(int start, int end, int pivot, int[] nums) {

        int partitionedIndex = start;
        int temp;
        for (int i = start; i <= end - 1; i++) {
            if (nums[i] <= pivot) {
                temp = nums[partitionedIndex];
                nums[partitionedIndex++] = nums[i];
                nums[i] = temp;
            }
        }
        temp = nums[partitionedIndex];
        nums[partitionedIndex] = nums[end];
        nums[end] = temp;
        return partitionedIndex;
    }

    public void quickSort(int start, int end, int[] nums) {
        if (start >= end)
            return;

        int pivot = getPivot(start, end, nums);
        int partitionedIndex = partition(start, end, pivot, nums);

        quickSort(start, partitionedIndex - 1, nums);
        quickSort(partitionedIndex + 1, end, nums);
    }
}