class Solution {

    Boolean t[][];
    public boolean canPartition(int[] nums) {
        int target=0;
      
      for(int i=0;i<nums.length;i++){
        target=target+nums[i];
      }

      if(target%2!=0){
        return false;
      }

      t= new Boolean[nums.length+1][target/2+1];

      return cP(nums,nums.length,target/2);

        
    }

    public boolean cP(int[] nums,int n,int target) {

      if(target==0){
        return true;
      }

      if(n==0){
        return false;

      }

      if(t[n][target]!=null){
        return t[n][target];
      }


      if(target>=nums[n-1]){
        return t[n][target]=cP(nums,n-1,target-nums[n-1])|| cP(nums,n-1,target);
      }else{
        return t[n][target]=cP(nums,n-1,target);
      }
        
    }
}