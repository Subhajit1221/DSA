## 01. Longest Common Substring

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/longest-common-substring1452/1)

### Problem Description

**Task:** Given two strings s1 and s2, find the length of the longest substring that appears in both strings.Note: The comparison is case-sensitive, meaning uppercase and lowercase characters are considered different (e.g., 'A' ≠ 'a').Examples:Input: s1 = "acbc", s2 = "abc"Output: 2Explanation: The longest common substring is "bc", which has a length of 2.Input: s1 = "YZ", s2 = "yz"

#### Examples

##### Example 1

- **Output:**
```text
0Explanation: Comparison is case-sensitive, so 'Y' ≠ 'y' and 'Z' ≠ 'z'. Hence, no common substring exists.Input: s1 = "abc", s2 = ""Output: 0Explanation: Since the second string is empty, no common substring exists.
```

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(m * n)
- **Expected Auxiliary Space Complexity:** O(n)

### Accepted Solutions (1)

#### Solution 1 (Java)

- **Submitted:** 2027-01-02 22:00:35
- **Status:** Correct
- **Marks:** 4

```java
class Solution {
    public int longCommSubstr(String s1, String s2) {
       
       int m=s1.length();
       int n=s2.length();
       int max=0;
       
      int t[][]=new int[m+1][n+1];
      
      for(int i=0;i<m+1;i++){
          for(int j=0;j<n+1;j++){
              
              if(i==0 || j==0){
                  t[i][j]=0;
              }else if(s1.charAt(i-1)==s2.charAt(j-1)){
                  t[i][j]=1+t[i-1][j-1];
                  max=Math.max(max,t[i][j]);
              }else{
                  t[i][j]=0;
              }
                  
              }
        }
        
        return max;
}
}
```

*Generated on: 02/01/2027, 22:00:49*