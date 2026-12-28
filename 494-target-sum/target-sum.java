class Solution { 

      int t[][];
    public int findTargetSumWays(int[] nums, int target) {

        int sum=0;

        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }

        if(sum < target || (sum-target)%2!=0){
           return 0;
        }

       


        

        

        int aim=(sum-target)/2;

         t=new int[nums.length+1][aim+1];

         for(int i=0;i<nums.length+1;i++){
            for(int j=0;j<aim+1;j++){
            t[i][j]=-1;
        }
        }

        return fn(nums,aim,nums.length);
        
    }

    public int fn(int[] nums, int target,int n) {

       
       if(n==0){
       if(target==0){
        return 1;
       }else{
        return 0;
       }

       }
       

       if(t[n][target]!=-1){
        return t[n][target];
       }


       if(target>=nums[n-1]){
        return t[n][target]=fn(nums,target-nums[n-1],n-1)+fn(nums,target,n-1);
       }else{
           return t[n][target]=fn(nums,target,n-1);
       }
        
       }
        
    }
