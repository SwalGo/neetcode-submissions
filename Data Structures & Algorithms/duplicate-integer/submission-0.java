class Solution {
    public boolean hasDuplicate(int[] nums) {
        
        Set<Integer> containsDuplicate = new HashSet();

        for(int i:nums){

            if(containsDuplicate.contains(i)){
                return true;
            }
            else{
                containsDuplicate.add(i);
            }
            
        }

        return false;

    }
}