## 01. Knapsack with Duplicate Items

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/knapsack-with-duplicate-items4201/1)

### Problem Description

**Task:** Given a set of item whose weights and values are represented by wt[] and val[] respectively. Also given a knapsack with a weight limit capacity. The task is to fill the knapsack in such a way that we get the maximum profit. Note: Each item can be taken any number of times.Examples:Input: val[] = [1, 1], wt[] = [2, 1], capacity = 3

#### Examples

##### Example 1

- **Output:**
```text
3
```
- **Explanation:** The optimal choice is to pick the 2nd element 3 times.

##### Example 2

- **Input:**
```text
val[] = [10, 40, 50, 70], wt[] = [1, 3, 4, 5], capacity = 8
```
- **Output:**
```text
0
```
- **Explanation:** We can't pick any element. Hence, total profit is 0.

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n * capacity)
- **Expected Auxiliary Space Complexity:** O(capacity)

### Accepted Solutions (1)

#### Solution 1 (Java)

- **Submitted:** 2027-01-01 12:37:49
- **Status:** Correct
- **Marks:** 4

```java
class Solution {
    
    int t[][];
    public int knapSack(int val[], int wt[], int capacity) {
        
        t=new int[val.length+1][capacity+1];
        
        for(int i=0;i<val.length+1;i++){
            for(int j=0;j<capacity+1;j++){
                t[i][j]=-1;
            }
        }
        
        return fn(val,wt,capacity,val.length);
        
    }
    
    public int fn(int val[],int wt[],int W, int n){
        
        if(n==0||W==0){
            return t[n][W]= 0;
        }
        if(t[n][W] !=-1 ){
            return t[n][W];
        }
        
        
        if(wt[n-1]<=W){
            return t[n][W]= Math.max(val[n-1]+fn(val,wt,W-wt[n-1],n),fn(val,wt,W,n-1));
        }else{
            return t[n][W]= fn(val,wt,W,n-1);
        }
    }
}
```

*Generated on: 01/01/2027, 12:38:07*