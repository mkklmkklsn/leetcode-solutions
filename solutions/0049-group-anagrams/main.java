class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> strsMap = new HashMap<>();
        int n = strs.length;
            for (int i=0; i<n; i++) {
                char[] strsArr = strs[i].toCharArray();
                Arrays.sort(strsArr);
                String key = new String(strsArr);

                if (!strsMap.containsKey(key)) {
                    strsMap.put(key, new ArrayList<>());
                }

                strsMap.get(key).add(strs[i]);
            }
        return new ArrayList<>(strsMap.values());
    }
}