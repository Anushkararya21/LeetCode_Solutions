class Solution {
    public boolean canAliceWin(int n) {
        int remove = 10 ;
        boolean ans = false ;
        int person = 1 ;

        while ( n >= remove ){

            n = n - remove ;
            remove = remove - 1 ;

            if ( person == 1 ){
                person = 2 ;
                ans = true ;
            }
            else{
                person = 1 ;
                ans = false ;
            }
        }
        return ans ;
    }
}