class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> maps = new HashMap<>();

        for (String s : strs) {
            int[] count = new int[26];
            for (int i = 0; i < s.length(); i++)
                count[s.charAt(i) - 'a']++;
            maps.computeIfAbsent(Arrays.toString(count), k -> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(maps.values());
    }
}
