class Solution {
    public int calculateScore(String word, String chars, int[] nums ) {
       int ans = 0 ;
        for ( int i = 0 ; i < nums.length ; i++ ){
            int k = 0 ;
            for ( int j = 0 ; j < word.length() ; j++ ){
                if ( word.charAt(j) == chars.charAt(i) ){
                    k++ ;
                }
                if ( k == nums[i] ) break ;
            }
            ans += k ;
        }
        return ans ;
    }
}