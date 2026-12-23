public class L4148_Total_Character_Score {

    /*
    You are given two strings word and chars, and an integer array limits of the same length as chars.

    For each index i, the first limits[i] occurrences of chars[i] in word each earn 1 point.

    Any further occurrences of chars[i] earn 0 points. Characters of word that are not in chars also earn 0 points.

    Return the total score of word, which is the sum of the points earned by all its characters.



    Example 1:

    Input: word = "aabbc", chars = "abc", limits = [2,1,3]

    Output: 4

    Explanation:

    Both occurrences of 'a' earn 1 point each.
    The first occurrence of 'b' earns 1 point, and the second earns 0 points.
    The only occurrence of 'c' earns 1 point.
    Therefore, the total score is 2 + 1 + 1 = 4.

    Example 2:

    Input: word = "aba", chars = "abc", limits = [1,2,5]

    Output: 2

    Explanation:

    The first occurrence of 'a' earns 1 point, and the second earns 0 points.
    The only occurrence of 'b' earns 1 point.
    'c' does not appear in word, so it earns 0 points.
    Therefore, the total score is 1 + 1 + 0 = 2.

    Example 3:

    Input: word = "leetcode", chars = "etc", limits = [2,1,2]

    Output: 4

    Explanation:

    The first 2 occurrences of 'e' earn 1 point each, and the third earns 0 points.
    The only occurrence of 't' earns 1 point.
    The only occurrence of 'c' earns 1 point.
    The remaining characters ('l', 'o', 'd') are not in chars, so they earn 0 points.
    Therefore, the total score is 2 + 1 + 1 = 4.



    Constraints:

    1 <= word.length <= 100
    1 <= chars.length == limits.length <= 26
    1 <= limits[i] <= 100
    word and chars consist of lowercase English letters.
    All characters in chars are unique.
     */

    public int calculateScore(String word, String chars, int[] limits) {
        /*
        题意：
        计算分数

        给定一个字符串
        在给定一个字符集 和 每个字符的数量限制
        对于限制数量内的每个字符，得到1分

        解法：
        遍历word，对于chars中每个字符计算count
        然后再遍历计数数组，计算出score

         */

        int score = 0;
        int[] count = new int[26];

        for (char c : word.toCharArray()) {
            count[c - 'a']++;
        }

        for (int i = 0; i < chars.length(); i++) {
            char c = chars.charAt(i);
            score += Math.min(count[c - 'a'], limits[i]);
        }

        return score;
    }

    public static void main(String[] args) {

        L4148_Total_Character_Score s = new L4148_Total_Character_Score();
        long sysDate1 = System.currentTimeMillis();

        String word = "aabbc";
        String chars = "abc";
        int[] limits = {2, 1, 3};

        int res = s.calculateScore(word, chars, limits);
        System.out.println(res);

        long sysDate2 = System.currentTimeMillis();
        System.out.println("\ntime ");
        System.out.print(sysDate2 - sysDate1);
    }
}