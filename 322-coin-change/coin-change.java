class Solution {

    int t[][];
    public int coinChange(int[] coins, int amount) {
        t=new int [coins.length+1][amount+1];

         
        for(int i=0;i<coins.length+1;i++){
            for(int j=0;j<amount+1;j++){
                t[i][j]=-1;
            }
        }
        


        int ans=fn(coins,amount,coins.length);

        return ans == Integer.MAX_VALUE-1 ? -1 : ans;

    }

    public int fn(int[] coins, int amount,int n){
        
        if(amount==0){
            return t[n][amount]=0;
        }

        if(n==0){
            return t[n][amount]=Integer.MAX_VALUE-1;
        }

       

        if(n==1){
            if(amount%coins[n-1]==0){
                return t[n][amount]=amount/coins[n-1];
            }else{
                return t[n][amount]=Integer.MAX_VALUE-1;
            }
        }

         if(t[n][amount]!=-1){
            return t[n][amount];
        }

        
           

        if(coins[n-1]<=amount){
            
                return t[n][amount]= Math.min(1+fn(coins,amount-coins[n-1],n),fn(coins,amount,n-1));
            
           
        }else{
            return t[n][amount]= fn(coins,amount,n-1);
        }
    }
}