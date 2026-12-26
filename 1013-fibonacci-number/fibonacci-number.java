class Solution {
    int t[]= new int[32];
    {
    for(int i=0;i<32;i++){
        t[i]=-1;
    }
    }
    public int fib(int n) {

        if(n==0 || n==1){
            return n;
        }

        if(t[n]!=-1){
            return t[n];
        }
        
        t[n]=fib(n-1)+fib(n-2);
        return t[n];
    }
}