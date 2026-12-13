import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

public class SET_G {
    public static void main(String[] args) {

        // 1. Binary to Decimal Conversion (without built-in conversion methods)
        long binaryInput = 1010L;
        long tempBin = binaryInput;
        int decimal = 0;
        int base = 1;
        while (tempBin > 0) {
            int lastDigit = (int) (tempBin % 10);
            decimal += lastDigit * base;
            base *= 2;
            tempBin /= 10;
        }
        System.out.println("Decimal (" + binaryInput + ") : " + decimal);

        // 2. Automorphic Number
        int n2 = 25;
        long sq2 = (long) n2 * n2;
        int tempN = n2;
        long modPower = 1;
        while (tempN > 0) {
            modPower *= 10;
            tempN /= 10;
        }
        if (sq2 % modPower == n2) {
            System.out.println("Automorphic");
        } else {
            System.out.println("Not Automorphic");
        }

        // 3. Find Leaders in an Array
        int[] leaderArr = {16, 17, 4, 3, 5, 2};
        System.out.println("Leaders : " + findLeaders(leaderArr));

        // 4. Rearrange Array in Alternating Positive and Negative Numbers
        int[] altArr = {1, 2, -3, -4, 5, -6};
        System.out.println("Alternating (+ / -) : " + Arrays.toString(rearrangeAlternating(altArr)));

        // 5. Remove Consecutive Duplicate Characters
        String dupStr = "aaabbccdaa";
        System.out.println("Without Consecutive Duplicates : " + removeConsecutiveDuplicates(dupStr));

        // 6. Find the Most Frequent Word (using HashMap)
        String sentence6 = "Java is good and Java is powerful";
        System.out.println("Most Frequent Word : " + mostFrequentWord(sentence6));

        // 7. Evaluate a Postfix Expression (using Stack)
        String postfix = "52+3*";
        System.out.println("Postfix Result : " + evaluatePostfix(postfix));

        // 8. Find the Celebrity in a Party (Two-Pointer Approach)
        int[][] knows = {
            {0, 1, 1},
            {0, 0, 1},
            {0, 0, 0}
        };
        int celeb = findCelebrity(knows);
        System.out.println(celeb != -1 ? "Celebrity = " + celeb : "No Celebrity");

        // 9. Minimum Size Subarray Sum (Positive integers, sum >= target)
        int[] minSubArr = {2, 3, 1, 2, 4, 3};
        int targetSum = 7;
        System.out.println("Min Subarray Length : " + minSubArrayLen(targetSum, minSubArr));

        // 10. Edit Distance Between Two Strings (DP)
        String word1 = "horse";
        String word2 = "ros";
        System.out.println("Edit Distance : " + editDistance(word1, word2));
    }

    private static List<Integer> findLeaders(int[] arr) {
        List<Integer> leadersRev = new ArrayList<>();
        int n = arr.length;
        int maxFromRight = arr[n - 1];
        leadersRev.add(maxFromRight);

        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] >= maxFromRight) {
                maxFromRight = arr[i];
                leadersRev.add(arr[i]);
            }
        }

        List<Integer> leaders = new ArrayList<>();
        for (int i = leadersRev.size() - 1; i >= 0; i--) {
            leaders.add(leadersRev.get(i));
        }
        return leaders;
    }

    private static int[] rearrangeAlternating(int[] arr) {
        List<Integer> pos = new ArrayList<>();
        List<Integer> neg = new ArrayList<>();

        for (int val : arr) {
            if (val >= 0) {
                pos.add(val);
            } else {
                neg.add(val);
            }
        }

        int[] res = new int[arr.length];
        int p = 0, q = 0, idx = 0;
        boolean turnPos = true;

        while (p < pos.size() && q < neg.size()) {
            if (turnPos) {
                res[idx++] = pos.get(p++);
            } else {
                res[idx++] = neg.get(q++);
            }
            turnPos = !turnPos;
        }
        while (p < pos.size()) {
            res[idx++] = pos.get(p++);
        }
        while (q < neg.size()) {
            res[idx++] = neg.get(q++);
        }
        return res;
    }

    private static String removeConsecutiveDuplicates(String s) {
        if (s == null || s.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(s.charAt(0));
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) != s.charAt(i - 1)) {
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }

    private static String mostFrequentWord(String sentence) {
        String cleaned = sentence.toLowerCase().replaceAll("[^a-z0-9\\s]", " ").trim();
        if (cleaned.isEmpty()) {
            return "";
        }
        String[] words = cleaned.split("\\s+");
        Map<String, Integer> map = new HashMap<>();
        for (String w : words) {
            map.put(w, map.getOrDefault(w, 0) + 1);
        }

        String bestWord = "";
        int bestCount = 0;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            String word = entry.getKey();
            int count = entry.getValue();
            if (count > bestCount || (count == bestCount && word.compareTo(bestWord) < 0)) {
                bestCount = count;
                bestWord = word;
            }
        }
        return bestWord;
    }

    private static int evaluatePostfix(String expr) {
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);
            if (Character.isWhitespace(ch)) {
                continue;
            }
            if (Character.isDigit(ch)) {
                stack.push(ch - '0');
            } else {
                int b = stack.pop();
                int a = stack.pop();
                switch (ch) {
                    case '+':
                        stack.push(a + b);
                        break;
                    case '-':
                        stack.push(a - b);
                        break;
                    case '*':
                        stack.push(a * b);
                        break;
                    case '/':
                        stack.push(a / b);
                        break;
                    default:
                        break;
                }
            }
        }
        return stack.isEmpty() ? 0 : stack.pop();
    }

    private static int findCelebrity(int[][] mat) {
        int n = mat.length;
        int a = 0;
        int b = n - 1;

        while (a < b) {
            if (mat[a][b] == 1) {
                a++; // a knows b, so a cannot be celebrity
            } else {
                b--; // a does not know b, so b cannot be celebrity
            }
        }

        int cand = a;
        for (int i = 0; i < n; i++) {
            if (i == cand) {
                continue;
            }
            if (mat[cand][i] == 1 || mat[i][cand] == 0) {
                return -1;
            }
        }
        return cand;
    }

    private static int minSubArrayLen(int target, int[] nums) {
        int left = 0;
        int sum = 0;
        int minLen = Integer.MAX_VALUE;

        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum >= target) {
                minLen = Math.min(minLen, right - left + 1);
                sum -= nums[left];
                left++;
            }
        }
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }

    private static int editDistance(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 0; i <= m; i++) {
            dp[i][0] = i;
        }
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j;
        }

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    int insertOp = dp[i][j - 1];
                    int deleteOp = dp[i - 1][j];
                    int replaceOp = dp[i - 1][j - 1];
                    dp[i][j] = 1 + Math.min(insertOp, Math.min(deleteOp, replaceOp));
                }
            }
        }
        return dp[m][n];
    }
}