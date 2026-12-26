class Solution {

    int t[]= new int[46];

    {
        for(int i=0;i<46;i++){
           t[i]=-1;
        }
    }
    public int climbStairs(int n) {

        if(n<=2){
            t[n]=n;
          return t[n];
        }

        if(t[n]!=-1){
            return t[n];
        }else{
            t[n]=climbStairs(n-1)+climbStairs(n-2);
            return t[n];
        }


        
        
    }
}