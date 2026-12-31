class Solution {
    public String trafficSignal(int x ) {
        if ( x == 0 ) return "Green" ;
        if ( x == 30 ) return "Orange" ;
        if ( x > 30 && x <= 90 ) return "Red" ;
        return "Invalid" ;
    }
}