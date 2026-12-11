class Solution {
    public boolean lemonadeChange(int[] arr ) {
        int five = 0 , ten = 0 ;
        for ( int i = 0 ; i < arr.length ; i++ ) {
            if ( arr[i] == 10 ){
                if ( five == 0 ) return false ;
                else { five-- ; ten++ ; }
            }
            else if ( arr[i] == 20 ){
                if ( five >= 1 && ten >= 1 ){
                    five-- ; ten-- ;
                }
                else if ( five >= 3 ) five -= 3 ;
                else return false ;
            }
            else five++ ;
        }
        return true ;
    }
}