class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Arrays.sort(nums);
        int n = nums.length;
        List<int[]> freqList = new ArrayList<>();
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (i == n - 1 || nums[i] != nums[i + 1]) {
                freqList.add(new int[]{nums[i], count});
                count = 1;
            } else {
                count++;
            }
        }

        freqList.sort((a, b) -> b[1] - a[1]);

        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = freqList.get(i)[0];
        }

        return result;
    } 
}
