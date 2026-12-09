class Solution {
    public int clumsy(int n) {
        Stack<Integer> st = new Stack<>();
        st.push(n);
        int i=0;

        for(int num = n-1; num >= 1 ;num--){
            if(i%4==0){
                st.push(st.pop() * num);
            }else if(i%4 == 1){
                st.push(st.pop() / num);
            } else if(i%4 == 2){
                st.push(num);
            }else{
                st.push(-num);
            }
            i++;
        }

        int ans =0;
        while(!st.isEmpty()){
            ans += st.pop();
        }
        return ans;
    }
}