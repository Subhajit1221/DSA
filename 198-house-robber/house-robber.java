class Solution {

    int t[];
    public int rob(int[] nums) {

        t=new int[nums.length+1];

        for(int i=0;i<nums.length+1;i++){
            t[i]=-1;
        }

     return fn(nums, nums.length);
        
    }

    public int fn(int nums[],int n){

        if(n<=0){
            return 0;
        }

        if(t[n]!=-1){
            return t[n];
        }

        return t[n]=Math.max(nums[n-1]+fn(nums,n-2),fn(nums,n-1));


    }
}