import java.util.Arrays;

public class L4117_Minimum_Range_After_Sum_Operations {

    /*
    You are given three integers a, b, and c.

    You may perform the following operation any number of times (including zero):

    Choose one of the three integers and replace it with the sum of the other two integers. The other two integers remain unchanged.
    The range of three integers is defined as the difference between the maximum value and the minimum value.

    Return the minimum range that can be obtained after performing the operation any number of times.



    Example 1:

    Input: a = 9, b = 2, c = 5

    Output: 5

    Explanation:

    One sequence of operations which results in the minimum range is as follows:

    Set a to b + c = 2 + 5 = 7. The three integers are now a = 7, b = 2, c = 5.
    The range of the three integers is max(7, 2, 5) - min(7, 2, 5) = 7 - 2 = 5.
    Example 2:

    Input: a = 5, b = 7, c = 6

    Output: 2

    Explanation:

    Without doing any operations, the range of the three integers is max(5, 7, 6) - min(5, 7, 6) = 7 - 5 = 2.

    Example 3:

    Input: a = 3, b = 3, c = 3

    Output: 0

    Explanation:

    Without doing any operations, the range of the three integers is max(3, 3, 3) - min(3, 3, 3) = 3 - 3 = 0.



    Constraints:

    1 <= a, b, c <= 100
     */

    public int minRange(int a, int b, int c) {
        /*
        题意：计算三个数经过操作后的最小range
        range定义为最大值和最小值的差值
        操作为：可以置换一个数为另外两个数的和

        思路：
        1，因为计算是最大值减去最小值，操作要么让最小值变大，要么让最大值变小
        2，实际情况，我们没法让最小值变大到小于原先的最大值
        3，所以，我们只需要考虑让最大值变小

        解法；
        找出最大值，然后比较另外两个数之和 和 最大值，谁小，就用谁替换最大值
        最后，比较替换后的最大值和最小值的差

         */

        int[] nums = new int[]{a, b, c};
        Arrays.sort(nums);
        int max = nums[2];
        if (nums[0] + nums[1] < max) {
            max = nums[0] + nums[1];
        }

        return max - nums[0];
    }

    public int minRange2(int a, int b, int c) {

        int min = Math.min(a, Math.min(b, c));
        int max = Math.max(a, Math.max(b, c));
        int mid = a + b + c - max - min;

        return Math.min(mid, max - min);
    }

    public static void main(String[] args) {

        L4117_Minimum_Range_After_Sum_Operations s = new L4117_Minimum_Range_After_Sum_Operations();
        long sysDate1 = System.currentTimeMillis();

        int a = 9;
        int b = 2;
        int c = 5;

        int res = s.minRange(a, b, c);
        System.out.println(res);

        long sysDate2 = System.currentTimeMillis();
        System.out.println("\ntime ");
        System.out.print(sysDate2 - sysDate1);
    }
}