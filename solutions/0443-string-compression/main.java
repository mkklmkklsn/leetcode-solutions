class Solution {
    public int compress(char[] chars) {
        int n = chars.length;
        int cursor = 0;
        int sum = 1;

        for (int i = 0; i < n; i++) {
            if (i == n - 1 || chars[i] != chars[i + 1]) {
                chars[cursor] = chars[i];
                cursor++;

                if (sum > 1) {
                    String countStr = String.valueOf(sum);

                    for (char c : countStr.toCharArray()) {
                        chars[cursor] = c;
                        cursor++;
                    }
                }

                sum = 1;
            } else {
                sum++;
            }
        }

        return cursor;
    }
}