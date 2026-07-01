class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        
        int[] count = new int[26]; // тут сомнительное ускорение, можно и [128] было использовать и не вычитать 'a'
        char[] sArr = s.toCharArray(); //это дало хороший прирост, когда преобразовал строки в массивы символов
        char[] tArr = t.toCharArray();
        int n = sArr.length; //это ускорило немного, чтобы не считать каждый раз в форе

        for (int i = 0; i < n; i++) {
            count[sArr[i]-'a']++;
            count[tArr[i]-'a']--;
        }

        for (int j = 0; j < 26; j++) {
            if (count[j] != 0) { //if в java это boolean, ругается, если как в C/C++ делать
                return false;
            }
        }

        return true;
    }
}

