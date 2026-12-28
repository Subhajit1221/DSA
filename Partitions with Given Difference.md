## 01. Partitions with Given Difference

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/partitions-with-given-difference/1)

### Problem Description

**Task:** Given an array arr[] and an integer diff, count the number of ways to partition the array into two subsets such that the difference between their sums is equal to diff.

> **Note:** A partition in the array means dividing an array into two subsets say S_1 and S_2 such that the union of S_1 and S_2 is equal to the original array and each element is present in only one of the subsets.

#### Examples

##### Example 1

- **Input:**
```text
arr[] = [5, 2, 6, 4], diff = 3
```
- **Output:**
```text
1
```
- **Explanation:** There is only one possible partition of this array. Partition : [6, 4], [5, 2]. The subset difference between subset sum is: (6 + 4) - (5 + 2) = 3.

##### Example 2

- **Input:**
```text
arr[] = [1, 1, 1, 1], diff = 0 Output: 6 Explanation: We can choose two 1's from indices [0,1], [0,2], [0,3], [1,2], [1,3], [2,3] and put them in sum1 and remaining two 1's in sum2.Thus there are total 6 ways for partition the array arr.
```

##### Example 3

- **Input:**
```text
arr[] = [3, 2, 5, 1], diff = 4 Output: 0Explanation: There is no possible partition of the array that satisfy the given difference.
```

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O( n*sum(arr))
- **Expected Auxiliary Space Complexity:** O( sum(arr))

### Accepted Solutions (1)

#### Solution 1 (Java)

- **Submitted:** 2026-12-29 00:14:17
- **Status:** Correct
- **Marks:** 4

```java
class Solution {
    
    int t[][];
    public int countPartitions(int[] arr, int diff) {
        
        int sum=0;
        
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
        
        if(sum<diff || (sum-diff)%2!=0){
            return 0;
        }

        int target=(sum-diff)/2;
        
        
        
        t=new int[arr.length+1][target+1];
        
        
        for(int i=0;i<arr.length+1;i++){
            for(int j=0;j<target+1;j++){
            t[i][j]=-1;
        }
        }
        
        return fn(arr,target,arr.length);
        
    }
    
    public int fn(int[] arr, int target,int n){
        
        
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
        
        
        if(target>=arr[n-1]){
            return t[n][target]=fn(arr,target-arr[n-1],n-1)+fn(arr,target,n-1);
        }else{
            return t[n][target]=fn(arr,target,n-1);
        }
    } 
}
```

*Generated on: 29/12/2026, 00:14:32*