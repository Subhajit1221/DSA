## 01. Rod Cutting

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/rod-cutting0840/1)

### Problem Description

**Task:** Given a rod of length n inches and an array price[], where price[i] denotes the value of a piece of length i (1-based Index). Determine the maximum value obtainable by cutting up the rod and selling the pieces.Note: The value of n is equal to the size of price array.Example:Input: price[] = [1, 5, 8, 9, 10, 17, 17, 20]Output: 22Explanation: The maximum obtainable value is 22 by cutting in two pieces of lengths 2 and 6, i.e., 5 + 17 = 22.Input: price[] = [3, 5, 8, 9, 10, 17, 17, 20]Output: 24Explanation: The maximum obtainable value is 24 by cutting the rod into 8 pieces of length 1, i.e, 8*price[1] = 8*3 = 24.Input: price[] = [3]Output: 3Explanation: There is only 1 way to pick a piece of length 1.

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n^2)
- **Expected Auxiliary Space Complexity:** O(n)

### Accepted Solutions (1)

#### Solution 1 (Java)

- **Submitted:** 2027-01-01 13:17:30
- **Status:** Correct
- **Marks:** 4

```java
class Solution {
    
    int t[][];
    public int cutRod(int[] price) {
        
        t=new int[price.length+1][price.length+1];
        
        for(int i=0;i<price.length+1;i++){
            for(int j=0;j<price.length+1;j++){
                t[i][j]=-1;
            }
        }
        
        return fn(price,price.length,price.length);
        
    }
    
    public int fn(int price[],int n,int L){
        
        if(n==0 || L==0){
            return t[n][L]= 0;
        }
        if(t[n][L]!=-1){
            return t[n][L];
        }
        
        if(n<=L){
            return t[n][L]=Math.max(price[n-1]+fn(price,n,L-n),fn(price,n-1,L));
        }else{
            return t[n][L]=fn(price,n-1,L);
        }
    }
}
```

*Generated on: 01/01/2027, 13:17:42*