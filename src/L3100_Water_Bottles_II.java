public class L3100_Water_Bottles_II {

    /*

    You are given two integers numBottles and numExchange.

    numBottles represents the number of full water bottles that you initially have. In one operation,
    you can perform one of the following operations:

    Drink any number of full water bottles turning them into empty bottles.
    Exchange numExchange empty bottles with one full water bottle. Then, increase numExchange by one.
    Note that you cannot exchange multiple batches of empty bottles for the same value of numExchange.
    For example, if numBottles == 3 and numExchange == 1, you cannot exchange 3 empty water bottles for 3 full bottles.

    Return the maximum number of water bottles you can drink.



    Example 1:
    Input: numBottles = 13, numExchange = 6
    Output: 15
    Explanation: The table above shows the number of full water bottles, empty water bottles, the value of numExchange,
    and the number of bottles drunk.

    Example 2:
    Input: numBottles = 10, numExchange = 3
    Output: 13
    Explanation: The table above shows the number of full water bottles, empty water bottles,
    the value of numExchange, and the number of bottles drunk.


    Constraints:

    1 <= numBottles <= 100
    1 <= numExchange <= 100

     */
    public int maxBottlesDrunk(int numBottles, int numExchange) {
        /*
        题意，给满瓶水的数量，以及x个空瓶换一批水
        当我们每次更换时，x需要+1
        需要计算：最终我们可以喝到多少瓶水

        思路：
        一个数字记录当前多少瓶 满瓶 - fullBottles
        一个数字记录当前多少瓶 空瓶 - emptyBottles
        当前交换阈值是多少 - exchangeThreshold
        一个数字记录当前喝了多少瓶水 - sum

        解法：
        模拟

         */

        int sum = numBottles;
        int emptyWB = numBottles;

        while (emptyWB >= numExchange) {
            sum += 1;
            emptyWB -= numExchange;
            numExchange += 1;

            emptyWB += 1;
        }

        return sum;
    }

    public int maxBottlesDrunk2(int numBottles, int numExchange) {
        int max = numBottles;
        int emptyWB = numBottles;

        while (emptyWB >= numExchange) {
            emptyWB = emptyWB - numExchange;
            numExchange++;
            max++;
            emptyWB++;
        }

        return max;
    }

    public static void main(String[] args) {

        L3100_Water_Bottles_II s = new L3100_Water_Bottles_II();
        long sysDate1 = System.currentTimeMillis();

        //        int numBottles = 13;
        //        int numExchange = 6;

        int numBottles = 10;
        int numExchange = 3;

        int res = s.maxBottlesDrunk(numBottles, numExchange);
        System.out.println(res);

        long sysDate2 = System.currentTimeMillis();
        System.out.println("\ntime ");
        System.out.print(sysDate2 - sysDate1);
    }
}