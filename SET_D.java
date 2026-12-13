import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;

public class SET_D {
    public static void main(String[] args) {

        // 1. Decimal to Binary (without built-in conversion methods)
        int dec = 10;
        if (dec == 0) {
            System.out.println("Binary : 0");
        } else {
            int tempDec = dec;
            StringBuilder binary = new StringBuilder();
            while (tempDec > 0) {
                binary.append(tempDec % 2);
                tempDec /= 2;
            }
            System.out.println("Binary (" + dec + ") : " + binary.reverse().toString());
        }

        // 2. Power of a Number (Exponentiation by Squaring)
        double x = 2;
        long n = 5;
        System.out.println("Power (" + x + "^" + n + ") : " + power(x, n));

        // 3. Sort 0s, 1s and 2s (Dutch National Flag Algorithm)
        int[] dnfArr = {0, 2, 1, 2, 0};
        int low = 0, mid = 0, high = dnfArr.length - 1;
        while (mid <= high) {
            if (dnfArr[mid] == 0) {
                int t = dnfArr[low];
                dnfArr[low] = dnfArr[mid];
                dnfArr[mid] = t;
                low++;
                mid++;
            } else if (dnfArr[mid] == 1) {
                mid++;
            } else {
                int t = dnfArr[mid];
                dnfArr[mid] = dnfArr[high];
                dnfArr[high] = t;
                high--;
            }
        }
        System.out.println("Sorted 0s, 1s, 2s : " + Arrays.toString(dnfArr));

        // 4. Spiral Matrix Traversal
        int[][] spiralMat = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.print("Spiral Order : ");
        printSpiral(spiralMat);
        System.out.println();

        // 5. Next Greater Element (using Stack)
        int[] ngeInput = {4, 5, 2, 25};
        int[] ngeResult = nextGreaterElements(ngeInput);
        System.out.println("Next Greater Elements : " + Arrays.toString(ngeResult));

        // 6. Group Anagrams (using HashMap)
        String[] words = {"eat", "tea", "tan", "ate", "nat", "bat"};
        List<List<String>> groupedAnagrams = groupAnagrams(words);
        System.out.println("Grouped Anagrams : " + groupedAnagrams);

        // 7. Trapping Rain Water
        int[] bars = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        System.out.println("Trapped Rain Water : " + trapRainWater(bars));

        // 8. Longest Increasing Subsequence (DP)
        int[] lisArr = {10, 9, 2, 5, 3, 7, 101, 18};
        System.out.println("LIS Length : " + lengthOfLIS(lisArr));

        // 9. Word Break Problem (DP)
        String sWord = "leetcode";
        List<String> dict = Arrays.asList("leet", "code");
        System.out.println("Word Break (" + sWord + ") : " + wordBreak(sWord, dict));

        // 10. Minimum Coins (DP)
        int[] coins = {1, 2, 5};
        int amount = 11;
        System.out.println("Minimum Coins : " + minCoins(coins, amount));
    }

    private static double power(double base, long exp) {
        if (exp == 0) {
            return 1;
        }
        if (exp < 0) {
            return 1.0 / power(base, -exp);
        }
        double half = power(base, exp / 2);
        if (exp % 2 == 0) {
            return half * half;
        }
        return base * half * half;
    }

    private static void printSpiral(int[][] mat) {
        if (mat.length == 0) {
            return;
        }
        int top = 0, bottom = mat.length - 1;
        int left = 0, right = mat[0].length - 1;

        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) {
                System.out.print(mat[top][c] + " ");
            }
            top++;

            for (int r = top; r <= bottom; r++) {
                System.out.print(mat[r][right] + " ");
            }
            right--;

            if (top <= bottom) {
                for (int c = right; c >= left; c--) {
                    System.out.print(mat[bottom][c] + " ");
                }
                bottom--;
            }

            if (left <= right) {
                for (int r = bottom; r >= top; r--) {
                    System.out.print(mat[r][left] + " ");
                }
                left++;
            }
        }
    }

    private static int[] nextGreaterElements(int[] arr) {
        int n = arr.length;
        int[] res = new int[n];
        Stack<Integer> stack = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() <= arr[i]) {
                stack.pop();
            }
            res[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(arr[i]);
        }
        return res;
    }

    private static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }

    private static int trapRainWater(int[] height) {
        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0;
        int water = 0;

        while (left < right) {
            if (height[left] < height[right]) {
                if (height[left] >= leftMax) {
                    leftMax = height[left];
                } else {
                    water += leftMax - height[left];
                }
                left++;
            } else {
                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    water += rightMax - height[right];
                }
                right--;
            }
        }
        return water;
    }

    private static int lengthOfLIS(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        int[] dp = new int[nums.length];
        Arrays.fill(dp, 1);
        int maxLen = 1;

        for (int i = 1; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            maxLen = Math.max(maxLen, dp[i]);
        }
        return maxLen;
    }

    private static boolean wordBreak(String s, List<String> wordDict) {
        Set<String> dictSet = new HashSet<>(wordDict);
        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;

        for (int i = 1; i <= s.length(); i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && dictSet.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[s.length()];
    }

    private static int minCoins(int[] coins, int amount) {
        int maxVal = amount + 1;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, maxVal);
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }
}