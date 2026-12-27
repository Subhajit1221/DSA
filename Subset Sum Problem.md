## 01. Subset Sum Problem

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/subset-sum-problem-1611555638/1)

### Problem Description

**Task:** Given an array of positive integers arr[] and a value sum, find if there is a subset of arr[] with sum equal to given sum. Examples:Input: arr[] = [3, 34, 4, 12, 5, 2], sum = 9Output: true

#### Examples

##### Example 1

- **Explanation:** Here there exists a subset with target sum = 9, 4+3+2 = 9.

##### Example 2

- **Input:**
```text
arr[] = [3, 34, 4, 12, 5, 2], sum = 30
```
- **Output:**
```text
trueExplanation: The entire array can be taken as a subset, giving 1 + 2 + 3 = 6.
```
- **Explanation:** There is no subset with target sum 30.Input: arr[] = [1, 2, 3], sum = 6

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(sum*n)
- **Expected Auxiliary Space Complexity:** O(sum)

### Accepted Solutions (1)

#### Solution 1 (Java)

- **Submitted:** 2026-12-27 21:12:52
- **Status:** Correct
- **Marks:** 4

```java
class Solution {

    Boolean t[][];



    public boolean isSubsetSum(int[] arr, int sum) {
        
        int target=sum;

        t=new Boolean[arr.length+1][target+1];

        return sumi(arr,target,arr.length);


    }

    public boolean sumi(int[] arr, int target,int n) {

        if(target==0){
            return true;
        }

        if(n==0){
            return false;
        }

        if(t[n][target]!=null){
            return t[n][target];
        }


        if(arr[n-1]<=target){
            t[n][target]=sumi(arr,target-arr[n-1],n-1)||sumi(arr,target,n-1);
            return t[n][target];

        }

        else{
            t[n][target]= sumi(arr,target,n-1);
            return t[n][target];
        }






    }


}
```

*Generated on: 27/12/2026, 21:22:49*