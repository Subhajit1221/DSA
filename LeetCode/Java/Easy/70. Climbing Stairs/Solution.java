class Solution {
    public int climbStairs(int n) {

        if(n<=2){
          return n;
        }


        return 1+climbStairs(n-1);
        
    }
}