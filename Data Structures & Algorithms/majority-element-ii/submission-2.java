class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> answer = new ArrayList<>();
        HashMap<Integer, Integer> countMap = new HashMap<>();
        int majorityElementCounter = nums.length / 3;
        for (int number : nums)
            countMap.put(number, countMap.getOrDefault(number, 0) + 1);

        for (Map.Entry<Integer, Integer> counter : countMap.entrySet()) {
            if (counter.getValue() > majorityElementCounter)
                answer.add(counter.getKey());
        }

        return answer;
    }
}