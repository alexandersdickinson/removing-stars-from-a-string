class Solution {
    public String removeStars(String s) {
        char[] chars = s.toCharArray();
        Deque<Integer> nonStarIndexes = new ArrayDeque<>();
        for (int i = 0; i < chars.length; ++i) {
            char c = chars[i];
            if (c != '*') {
                nonStarIndexes.push(i);
                continue;
            }
            if (nonStarIndexes.isEmpty()) {
                continue;
            }
            int nonStarIndex = nonStarIndexes.pop();
            chars[nonStarIndex] = '*';
        }
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < chars.length; ++i) {
            char c = chars[i];
            if (c != '*') {
                builder.append(c);
            }
        }
        return builder.toString();
    }
}
