public class L4153_Maximum_Reachable_Level {

    /*
    You are given four integers x, fastRate, slowRate, and t,
        where x is the current level and t is the total available time in minutes.

    Advancing from any level p to level p + 1 follows these rules:

    It takes fastRate minutes if p < 70.
    It takes slowRate minutes if p >= 70.
    A level is gained only after its full required time has elapsed.
    The level cannot exceed 100.
    Return the maximum level achievable within t minutes.


    Example 1:
    Input: x = 68, fastRate = 2, slowRate = 5, t = 9
    Output: 71

    Explanation:
    Advancing from level 68 to level 70 takes 2 + 2 = 4 minutes.
    Advancing from level 70 to level 71 takes another 5 minutes, bringing the total to 4 + 5 = 9 minutes.
    All 9 minutes are used, so no further level can be gained.
    Therefore, the maximum achievable level is 71.

    Example 2:
    Input: x = 70, fastRate = 2, slowRate = 5, t = 12
    Output: 72

    Explanation:
    Advancing from level 70 to level 71 takes 5 minutes.
    Advancing from level 71 to level 72 takes another 5 minutes, bringing the total to 5 + 5 = 10 minutes.
    The remaining 2 minutes are insufficient to reach level 73.
    Therefore, the maximum achievable level is 72.


    Constraints:
    1 <= x <= 100
    1 <= fastRate <= slowRate <= 100
    1 <= t <= 1000
     */

    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        /*
        题意：
        给定当前level，以及快速度、慢速度，可用时间t
        在70级以下，用快速度
        在70级以上，用慢速度

        求：
        能达到的最高level
        （最高level不超过100）

        思路：
        1，判断x距离70的距离，消费掉快速度

         */

        if (x >= 70) {
            int diff = t / slowRate;
            return Math.min(x + diff, 100);
        }
        else {
            // 先看能不能到70级
            int diff = t / fastRate;
            if (x + diff < 70) {
                return x + diff;
            }

            diff = 70 - x;
            int remain = t - diff * fastRate;
            int diff2 = remain / slowRate;
            return Math.min(70 + diff2, 100);
        }
    }

    public static void main(String[] args) {

        L4153_Maximum_Reachable_Level s = new L4153_Maximum_Reachable_Level();
        long sysDate1 = System.currentTimeMillis();

        int x = 68;
        int fastRate = 2;
        int slowRate = 5;
        int t = 9;

        int res = s.maxLevel(x, fastRate, slowRate, t);
        System.out.println(res);

        long sysDate2 = System.currentTimeMillis();
        System.out.println("\ntime ");
        System.out.print(sysDate2 - sysDate1);
    }
}