class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashMap<Integer, Integer> numsHash = new HashMap<>();
        for(int i=0; i<nums.length; i++)
            {
                if(numsHash.containsKey(nums[i]))
                    return true;
                numsHash.put(nums[i], i);
            }
        return false;
    }
}