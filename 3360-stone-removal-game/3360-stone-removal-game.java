class Solution {
    public boolean canAliceWin(int n) {
       int r=10;
       int turn =0;
       while(n>=r){
         n -= r;
         r--;
         turn = (turn+1)%2;
       } 
       if(turn ==0) return false;
       return true;
    }
}