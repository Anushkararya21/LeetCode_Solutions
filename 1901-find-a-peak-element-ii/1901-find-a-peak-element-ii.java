class Solution {
    public int[] findPeakGrid(int[][] nums ) {

        int[] ans = new int[2] ;
        int m = nums.length ;
        int n = nums[0].length ;

        for ( int i = 0 ; i < m ; i++ ){
            for ( int j = 0 ; j < n ; j++ ){
                int x = nums[i][j] ;
                if ( ( i == 0 ||  nums[i-1][j] < x ) && ( i == m-1 || nums[i+1][j] < x ) && ( j == 0 || nums[i][j-1] < x ) && ( j + 1 == n ||  nums[i][j+1] < x ) ) {
                    ans[0] = i ; ans[1] = j ; break ;
                }
            }
        }
        return ans ;
    }
}