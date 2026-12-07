class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        int length = 0;
        for (String s : strs) {
            length = s.length();
            sb.append(length).append('#').append(s);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> answer = new ArrayList<>();

        StringBuilder sb = null;
        int length = 0;
        for (int i = 0; i < str.length(); i++) {
            if (Character.isDigit(str.charAt(i)))
                length = (length * 10) + (str.charAt(i) - '0');
            else if (i > 0 && str.charAt(i) == '#' && Character.isDigit(str.charAt(i - 1))) {
                answer.add(str.substring(i + 1, i + length + 1));
                i += length;
                length = 0;
            }
        }

        return answer;
    }
}
