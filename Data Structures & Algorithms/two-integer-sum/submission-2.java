class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        HashMap<Integer,Integer> numsElement = new HashMap<>();

        for(int i=0 ;i<nums.length;i++){
            
            int complement = target - nums[i];
            if(numsElement.containsKey(complement)){
                return new int[]{numsElement.get(complement),i} ;
            }

            numsElement.put(nums[i],i);

        }

        return new int[]{};
    }
}
