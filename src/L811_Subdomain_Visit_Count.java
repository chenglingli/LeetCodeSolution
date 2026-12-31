import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class L811_Subdomain_Visit_Count {

    /**
     * A website domain "discuss.leetcode.com" consists of various subdomains.
     * At the top level, we have "com", at the next level, we have "leetcode.com" and at the lowest level, "discuss.leetcode.com".
     * When we visit a domain like "discuss.leetcode.com", we will also visit the parent domains "leetcode.com" and "com" implicitly.
     * <p>
     * A count-paired domain is a domain that has one of the two formats "rep d1.d2.d3" or "rep d1.d2"
     * where rep is the number of visits to the domain and d1.d2.d3 is the domain itself.
     * <p>
     * For example, "9001 discuss.leetcode.com" is a count-paired domain that indicates that discuss.leetcode.com was visited 9001 times.
     * Given an array of count-paired domains cpdomains, return an array of the count-paired domains of each subdomain in the input.
     * You may return the answer in any order.
     * <p>
     * <p>
     * <p>
     * Example 1:
     * Input: cpdomains = ["9001 discuss.leetcode.com"]
     * Output: ["9001 leetcode.com","9001 discuss.leetcode.com","9001 com"]
     * Explanation: We only have one website domain: "discuss.leetcode.com".
     * As discussed above, the subdomain "leetcode.com" and "com" will also be visited. So they will all be visited 9001 times.
     * <p>
     * Example 2:
     * Input: cpdomains = ["900 google.mail.com", "50 yahoo.com", "1 intel.mail.com", "5 wiki.org"]
     * Output: ["901 mail.com","50 yahoo.com","900 google.mail.com","5 wiki.org","5 org","1 intel.mail.com","951 com"]
     * Explanation: We will visit "google.mail.com" 900 times, "yahoo.com" 50 times, "intel.mail.com" once and "wiki.org" 5 times.
     * For the subdomains, we will visit "mail.com" 900 + 1 = 901 times, "com" 900 + 50 + 1 = 951 times, and "org" 5 times.
     * <p>
     * <p>
     * Constraints:
     * 1 <= cpdomain.length <= 100
     * 1 <= cpdomain[i].length <= 100
     * cpdomain[i] follows either the "repi d1i.d2i.d3i" format or the "repi d1i.d2i" format.
     * repi is an integer in the range [1, 104].
     * d1i, d2i, and d3i consist of lowercase English letters.
     */

    public List<String> subdomainVisits(String[] cpdomains) {
        /*
        题意：
        给定一组域名的访问次数，计算每个子域名的访问字数

        思路：
        用一个map记录每个域名的访问次数
        遍历每个域名，拆分出子域名
        更新map

         */

        Map<String, Integer> map = new HashMap<>();

        for (String cpdomain : cpdomains) {
            int spaceIndex = cpdomain.indexOf(' ');
            int count = Integer.parseInt(cpdomain.substring(0, spaceIndex));
            String domain = cpdomain.substring(spaceIndex + 1);

            map.put(domain, map.getOrDefault(domain, 0) + count);
            while (domain.contains(".")) {
                int dotIndex = domain.indexOf('.');
                String subDomain = domain.substring(dotIndex + 1);
                map.put(subDomain, map.getOrDefault(subDomain, 0) + count);
                domain = subDomain;
            }
        }

        List<String> res = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            res.add(entry.getValue() + " " + entry.getKey());
        }
        return res;
    }

    public static void main(String[] args) {

        L811_Subdomain_Visit_Count s = new L811_Subdomain_Visit_Count();
        long sysDate1 = System.currentTimeMillis();

        String[] cpdomains = {"900 google.mail.com", "50 yahoo.com", "1 intel.mail.com", "5 wiki.org"};
        List<String> res = s.subdomainVisits(cpdomains);
        System.out.println(res);

        long sysDate2 = System.currentTimeMillis();
        System.out.println("\ntime ");
        System.out.print(sysDate2 - sysDate1);
    }
}