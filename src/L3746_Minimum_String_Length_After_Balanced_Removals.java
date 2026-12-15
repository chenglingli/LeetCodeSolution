public class L3746_Minimum_String_Length_After_Balanced_Removals {

    /*
    You are given a string s consisting only of the characters 'a' and 'b'.

    You are allowed to repeatedly remove any substring where the number of 'a' characters is equal to the number of 'b' characters.
    After each removal, the remaining parts of the string are concatenated together without gaps.

    Return an integer denoting the minimum possible length of the string after performing any number of such operations.



    Example 1:

    Input: s = "aabbab"

    Output: 0

    Explanation:

    The substring "aabbab" has three 'a' and three 'b'. Since their counts are equal,
    we can remove the entire string directly. The minimum length is 0.

    Example 2:

    Input: s = "aaaa"

    Output: 4

    Explanation:

    Every substring of "aaaa" contains only 'a' characters. No substring can be removed as a result, so the minimum length remains 4.

    Example 3:

    Input: s = "aaabb"

    Output: 1

    Explanation:

    First, remove the substring "ab", leaving "aab". Next, remove the new substring "ab", leaving "a".
    No further removals are possible, so the minimum length is 1.



    Constraints:

    1 <= s.length <= 10^5
    s[i] is either 'a' or 'b'.

     */
    public int minLengthAfterRemovals(String s) {
        /*
        题意：给定一个字符串，只包含a和b

        允许的操作：
        操作任意次，每次移除a和b数量相等的子串

        期望：
        得到长度最小的字符串，返回长度

        思路：
        1，每次移除等同数量的a和b，那么最终剩下的字符串，要么是a，要么是b
        2，那么问题就变成了：
        如何将字符串转换为全是a或者b
        3，统计a和b的个数，返回差值

         */

        int aCount = 0;
        for (char c : s.toCharArray()) {
            if (c == 'a') {
                aCount++;
            }
        }

        int bCount = s.length() - aCount;
        return Math.abs(aCount - bCount);
    }

    public int minLengthAfterRemovals2(String s) {
        int[] ab = new int[2];

        for (char c : s.toCharArray()) {
            ab[c - 'a']++;
        }

        return Math.abs(ab[0] - ab[1]);
    }

    public static void main(String[] args) {

        L3746_Minimum_String_Length_After_Balanced_Removals s = new L3746_Minimum_String_Length_After_Balanced_Removals();
        long sysDate1 = System.currentTimeMillis();

        String ss = "aabbab";
        int res = s.minLengthAfterRemovals(ss);
        System.out.println(res);

        long sysDate2 = System.currentTimeMillis();
        System.out.println("\ntime ");
        System.out.print(sysDate2 - sysDate1);
    }
}