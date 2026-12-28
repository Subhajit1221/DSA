class Solution {
    Boolean t[][];
    public int lastStoneWeightII(int[] stones) {

        

        int sum=0;

        for(int i=0;i<stones.length;i++){
            sum=sum+stones[i];
        }

        t=new Boolean[stones.length+1][sum/2+1];

        fn(stones,sum/2);
        
        int mini=Integer.MAX_VALUE;

        for(int i=0;i<=(sum)/2;i++){
           if(t[stones.length][i]){
            mini=Math.min(mini,sum-2*i);
           }
        }

        return mini;
        
    }

    public void fn(int stones[],int sum){

         //Base Case or Initialization

        for(int i=0;i<stones.length+1;i++){
            for(int j=0;j<sum+1;j++){
                if(i==0){
                    t[i][j]=false;
                }
                if(j==0){
                    t[i][j]= true;
                }
            }            
        }

        //

        for(int i=1;i<stones.length+1;i++){
            for(int j=1;j<sum+1;j++){
                if(stones[i-1]<=j ){
                    t[i][j]=t[i-1][j-stones[i-1]] || t[i-1][j];
                }else{
                     t[i][j]=t[i-1][j];
                }
            }            
        }



        
    }
}