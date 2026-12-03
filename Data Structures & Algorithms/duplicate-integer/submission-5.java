class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> record = new HashSet<>();

        for (int i : nums) {
            if (record.contains(i))
                return true;
            record.add(i);
        }

        return false;
    }
}