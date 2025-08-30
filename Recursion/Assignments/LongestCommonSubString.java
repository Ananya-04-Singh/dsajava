package Recursion.Assignments;
public class LongestCommonSubString {

    public static int longestCommonSubstrings(String s1, String s2) {
        return lcsHelper(s1, s2, s1.length(), s2.length(), 0);
    }
    private static int lcsHelper(String s1, String s2, int i, int j, int count) {
        if (i == 0 || j == 0)    // Base case
            return count;
        int count1 = count;
        // recursive call if condition is true
        if (s1.charAt(i - 1) == s2.charAt(j - 1))  
            count1 = lcsHelper(s1, s2, i - 1, j - 1, count + 1);
        // move s1 to left and recursive call
        int count2 = lcsHelper(s1, s2, i - 1, j, 0);
        // move s2 to left and recursive call
        int count3 = lcsHelper(s1, s2, i, j - 1, 0);
        return Math.max(count1, Math.max(count2, count3));
    }
    public static void main(String[] args) {
        String s1 = "abcdf";
        String s2 = "zbcdf";
     // Call the function and print the result
        int result = longestCommonSubstrings(s1, s2);
        System.out.println("Length of LongestCommonSubstring: " + result);
    }
}
