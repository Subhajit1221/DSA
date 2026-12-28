## 01. Count Subsets with Sum

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/perfect-sum-problem5633/1)

### Problem Description

**Task:** Given an array arr[] of non-negative integers and an integer target, count all subsets of the array whose sum is equal to the given target.Examples:Input: arr[] = [5, 2, 3, 10, 6, 8], target = 10

#### Examples

##### Example 1

- **Output:**
```text
3
```
- **Explanation:** The empty subset is the only subset with a sum of 0.

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n*target)
- **Expected Auxiliary Space Complexity:** O(n*target)

### Accepted Solutions (1)

#### Solution 1 (Java)

- **Submitted:** 2026-12-28 12:24:35
- **Status:** Correct
- **Marks:** 4

```java
class Solution {
    static int t[][];
    static int perfectSum(int[] arr, int target) {
        
        t= new int[arr.length+1][target+1];
        
        for(int i=0;i<arr.length+1;i++){
            for(int j=0;j<target+1;j++){
                t[i][j]=-1;
            }
        }
        
        return fn(arr,target,arr.length);

            }

            static int fn(int[] nums, int target,int n) {

               if(n==0){
                   if(target==0){
                       return 1;
                   }
                   else{
                       return 0;
                   }
               }
               
               if(t[n][target]!=-1){
                   return t[n][target];
               }


               if(nums[n-1]<=target){
                return t[n][target]=fn(nums,target-nums[n-1],n-1)+fn(nums,target,n-1);
               }else{
                return t[n][target]=fn(nums,target,n-1);
               }

            }
        }
```

*Generated on: 28/12/2026, 12:24:49*