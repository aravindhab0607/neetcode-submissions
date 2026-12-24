class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> filter = new HashSet<>();
        for( int i = 0; i < nums.length; i++ ){
            if( filter.contains( nums[i] ) ){
                return true;
            }else{
                filter.add( nums[i] );
            }
        }

        return false;
    }
}