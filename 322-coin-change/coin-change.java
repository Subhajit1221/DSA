class Solution {

    int t[][];
    public int coinChange(int[] coins, int amount) {
        t=new int [coins.length+1][amount+1];

         
        for(int i=0;i<coins.length+1;i++){
            for(int j=0;j<amount+1;j++){
                t[i][j]=-2;
            }
        }
        


        return fn(coins,amount,coins.length);

    }

    public int fn(int[] coins, int amount,int n){
        
        if(amount==0){
            return t[n][amount]=0;
        }

        if(n==0){
            return t[n][amount]=-1;
        }

        if(t[n][amount]!=-2){
            return t[n][amount];
        }
           

        if(coins[n-1]<=amount){
            int include=fn(coins,amount-coins[n-1],n);
            int exclude=fn(coins,amount,n-1);

            if(include==-1 && exclude==-1){
               return t[n][amount]= -1;
            }else if(include==-1){
                return t[n][amount]= exclude;
            }else if(exclude==-1){
                return t[n][amount]= 1+include;
            }else{
                return t[n][amount]= Math.min(1+include,exclude);
            }
           
        }else{
            return t[n][amount]= fn(coins,amount,n-1);
        }
    }
}