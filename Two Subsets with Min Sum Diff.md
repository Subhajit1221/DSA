## 01. Two Subsets with Min Sum Diff

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/minimum-sum-partition3317/1)

### Problem Description

**Task:** Given an array arr[] containing non-negative integers, divide it into two sets set1 and set2 such that the absolute difference between their sums is minimum and find the minimum difference.Note: One of the sets may be empty (its sum is then 0).Examples:Input: arr[] = [1, 6, 11, 5]

#### Examples

##### Example 1

- **Output:**
```text
1 Subset1 = [1], sum of Subset1 = 1 Subset2 = [], sum of Subset2 = 0Hence, minimum difference is 1.
```

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n*|sum of array elements|)
- **Expected Auxiliary Space Complexity:** O(n*|sum of array elements|)

### Accepted Solutions (1)

#### Solution 1 (Java)

- **Submitted:** 2026-12-28 20:14:42
- **Status:** Correct
- **Marks:** 8

```java
class Solution {
    Boolean t[][];
    public int minDifference(int arr[]) {
        int target=0;
        
        for(int i=0;i<arr.length;i++){
           target=target+arr[i]; 
        }
        
        t= new Boolean[arr.length+1][target+1];
        
        
        fn(arr,arr.length,target);
        
        
        int mini = Integer.MAX_VALUE;
        
        for(int i=0;i<=target/2;i++){
            if(t[arr.length][i]==true){
                mini=Math.min(mini,target-2*i);
            }
        }
        
        
        return mini;
        
    }
    
    public void fn(int arr[],int n, int target){
        
        for(int i=0;i<n+1;i++){
            for(int j=0;j<target+1;j++){
                
                if(i==0){
                    t[i][j]=false;
                }
                
                if(j==0){
                    t[i][j]=true;
                }
            }
        }
        
        
        for(int i=1;i<n+1;i++){
            for(int j=1;j<target+1;j++){
                
               if(arr[i-1]<=j){
                   t[i][j]=t[i-1][j-arr[i-1]]||t[i-1][j];
               }else{
                   
                  t[i][j]= t[i-1][j];
                   
               }
            }
        }
    }
}
```

*Generated on: 28/12/2026, 20:15:00*