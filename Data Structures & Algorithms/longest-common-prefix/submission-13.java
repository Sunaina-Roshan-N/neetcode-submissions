class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder answer = new StringBuilder();

        for (int j = 0; j < strs[0].length(); j++) {
            for (int i = 1; i < strs.length; i++) {
                if (strs[i].length() - 1 < j || strs[0].charAt(j) != strs[i].charAt(j))
                    return answer.toString();
            }
            answer.append(strs[0].charAt(j));
        }

        return answer.toString();
    }
}