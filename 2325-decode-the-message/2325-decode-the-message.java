class Solution {
    public String decodeMessage(String key, String message) {

        HashMap< Character , Character > map = new HashMap<>() ;

        char ch = 'a' ;

        for ( int i = 0 ; i < key.length() ; i++ ){
            if ( key.charAt(i) == ' ' ) continue ;
            if( !map.containsKey( key.charAt(i) ) ){
                map.put( key.charAt(i) , ch ) ;
                ch++ ;
            }
            if ( ch > 'z' ) break ;
        }

        StringBuilder sb = new StringBuilder() ;

        for ( int i = 0 ; i < message.length() ; i++ ){

            char c = message.charAt(i) ;

            if ( c == ' ' ){
                sb.append( ' ' ) ;
            }
            else {
                sb.append( map.get( message.charAt(i) ) ) ;
            }

        }
        return sb.toString() ;
    }
}