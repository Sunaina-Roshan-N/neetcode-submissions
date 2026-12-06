class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> elementFrequency = new HashMap<>();
        List<Integer>[] frequencyList = new ArrayList[nums.length + 1];

        // 1. Count frequencies
        for (int num : nums) {
            elementFrequency.put(num, elementFrequency.getOrDefault(num, 0) + 1);
        }

        // 2. Group numbers by frequency using entrySet()
        for (Map.Entry<Integer, Integer> entry : elementFrequency.entrySet()) {
            int num = entry.getKey();
            int freq = entry.getValue();
            if (frequencyList[freq] == null) {
                frequencyList[freq] = new ArrayList<>();
            }
            frequencyList[freq].add(num);
        }

        int[] answer = new int[k];
        for (int i = nums.length; i > 0 && k > 0; i--) {
            if (frequencyList[i] != null && !frequencyList[i].isEmpty()) {

                while (!frequencyList[i].isEmpty())
                    answer[k-- - 1] = frequencyList[i].remove(0);

            }
        }

        return answer;
    }
}
