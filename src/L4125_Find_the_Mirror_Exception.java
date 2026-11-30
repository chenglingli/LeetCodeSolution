import java.util.HashSet;
import java.util.Set;

public class L4125_Find_the_Mirror_Exception {

    /*

    You are given an integer array nums.

    An integer in nums is a Mirror Exception if reversing its digits (ignoring leading zeros) produces an integer that is not in nums.

    Return the value of the Mirror Exception, or -1 if none exists.

    It is guaranteed that at most one distinct value in nums is a Mirror Exception, even if it appears multiple times.



    Example 1:

    Input: nums = [19,18,18,18,91]

    Output: 18

    Explanation:

    The distinct integers in nums are 18, 19, and 91.
    The reverse of 19 is 91, which is present in nums.
    The reverse of 91 is 19, which is present in nums.
    The reverse of 18 is 81, which is not present in nums.
    Therefore, 18 is the Mirror Exception.

    Example 2:

    Input: nums = [7]

    Output: -1

    Explanation:
    The reverse of 7 is 7 itself, which is present in nums.
    Therefore, no Mirror Exception exists, and we return -1.


    Constraints:
    1 <= nums.length <= 100
    1 <= nums[i] <= 100
    It is guaranteed that at most one distinct value in nums is a Mirror Exception.
     */

    public int findMirrorException(int[] nums) {

        /*
        题意：
        一个数字数组，找出一个数，这个数反转不在数组里
        如果找不到，返回-1

        做多只有一个满足这样条件的数

        思路
        用一个set存一下数组，然后遍历数组，保存每个数的反转到set里
        如果set里有这个数，说明找到了
        否则，找不到
         */

        if (nums == null || nums.length == 0)
            return -1;

        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        for (int num : nums) {
            int rev = reverse(num);
            if (!set.contains(rev)) {
                return num;
            }
        }

        return -1;
    }

    int reverse(int x) {
        int res = 0;

        while (x != 0) {
            int digit = x % 10;
            x /= 10;
            if (res > Integer.MAX_VALUE / 10 || res < Integer.MIN_VALUE / 10) return 0;
            res = res * 10 + digit;
        }

        return res;
    }



    public static void main(String[] args) {

        L4125_Find_the_Mirror_Exception s = new L4125_Find_the_Mirror_Exception();
        long sysDate1 = System.currentTimeMillis();

        int[] nums = {19, 18, 18, 18, 91};

        int res = s.findMirrorException(nums);
        System.out.println(res);

        long sysDate2 = System.currentTimeMillis();
        System.out.println("\ntime ");
        System.out.print(sysDate2 - sysDate1);
    }
}