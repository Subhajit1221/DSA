class Solution {

    int t[];
    public int rob(int[] nums) {

        if(nums.length==1){
            return nums[0];
        }

        int[] first = Arrays.copyOfRange(nums, 0, nums.length-1);
        int[] second = Arrays.copyOfRange(nums, 1, nums.length);

        t=new int[first.length+1];

        for(int i=0;i<first.length+1;i++){
            t[i]=-1;
        }
        int case1=fn(first, first.length);
        
        for(int i=0;i<second.length+1;i++){
            t[i]=-1;
        }  

        int case2=fn(second, second.length);
       
       

     return Math.max(case1,case2);
        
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