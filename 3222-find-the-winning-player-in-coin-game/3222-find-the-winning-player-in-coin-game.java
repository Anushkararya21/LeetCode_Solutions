class Solution {
    public String winningPlayer(int x, int y) {
        boolean ans=true;
        while(x>=1 && y>=4){
            ans=!ans;
            x-=1;
            y-=4;
        }
        if(ans){
            return "Bob";
        }
        return "Alice";
    }
}