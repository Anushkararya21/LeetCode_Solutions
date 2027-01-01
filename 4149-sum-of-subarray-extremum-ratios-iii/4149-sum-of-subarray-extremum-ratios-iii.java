class Solution {
    public long extremumRatioSum(int[] nums) {
        long ans = 0 ;
        int j = 0 ;
        if ( nums.length == 1 ) return 1 ;
        
        for ( int i = 0 ; i < nums.length ; i++ ){
            j = i ; 
            int k = 0 ;
            while ( j < nums.length && nums[i] == nums[j] ){
                k++; 
                j++;
            }
            ans += ((long)k*(k+1)) / 2 ;
            i = j - 1 ;
        }
        return ans ;
    }
}