class Solution {
    public boolean hasDuplicate(int[] nums) {
        
        Set<Integer> seen = new HashSet<>();

        for( int el: nums){
            if(!seen.add(el)){
                 return true;
            }
        }

        return false;
    }
}