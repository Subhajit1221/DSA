class Solution {

    int t[][];
    public int longestCommonSubsequence(String text1, String text2) {

        int m=text1.length();
        int n=text2.length();

        

        t = new int[m+1][n+1];

        for(int i=0; i<=m; i++){
               for(int j=0; j<=n; j++){
                t[i][j] = -1;
            }
        }
        return fn(text1,text2,m,n);
    }

    public int fn(String x, String y, int m, int n){

        if(n==0|| m==0){
            return t[m][n]=0;
        }

        if(t[m][n]!=-1){
            return t[m][n];
        }

        if(x.charAt(m-1)==y.charAt(n-1)){
            return t[m][n]= 1+fn(x,y,m-1,n-1);
        }else{
            return t[m][n]= Math.max(fn(x,y,m-1,n),
                            fn(x,y,m,n-1));
        }
    }
}