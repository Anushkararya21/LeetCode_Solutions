class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder( s ) ;

        if ( s.length() == 1 ) return s ;

        for ( int i = 1 ; i < s.length() ; i += 2 ){
            sb.setCharAt( i , (char) (s.charAt(i-1) + s.charAt(i) - '0') ) ;
        }
        return sb.toString() ;
    }
}