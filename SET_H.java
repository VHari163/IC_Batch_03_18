import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;

public class SET_H {
    public static void main(String[] args) {

        // 1. Find the Sum of Prime Digits (2, 3, 5, 7)
        long primeDigitInput = 1234567L;
        long temp1 = Math.abs(primeDigitInput);
        int primeDigitSum = 0;
        while (temp1 > 0) {
            int digit = (int) (temp1 % 10);
            if (digit == 2 || digit == 3 || digit == 5 || digit == 7) {
                primeDigitSum += digit;
            }
            temp1 /= 10;
        }
        System.out.println("Sum of Prime Digits : " + primeDigitSum);

        // 2. Happy Number
        int happyInput = 19;
        System.out.println(happyInput + " : " + (isHappyNumber(happyInput) ? "Happy Number" : "Not Happy Number"));

        // 3. Find the Union of Two Arrays (without duplicate elements)
        int[] unionA = {1, 2, 3};
        int[] unionB = {2, 3, 4};
        System.out.println("Union : " + findUnion(unionA, unionB));

        // 4. Find the Maximum Difference arr[j] - arr[i] where j > i
        int[] diffArr = {2, 3, 10, 6, 4, 8, 1};
        System.out.println("Maximum Difference : " + maxDifference(diffArr));

        // 5. Validate a Password
        String pwd = "Java@123";
        System.out.println("Password (" + pwd + ") : " + (isValidPassword(pwd) ? "Valid Password" : "Invalid Password"));

        // 6. Find the Smallest Window Containing All Characters
        String mainStr = "ADOBECODEBANC";
        String targetStr = "ABC";
        System.out.println("Smallest Window : " + minWindow(mainStr, targetStr));

        // 7. Implement a Queue Using Two Stacks
        QueueUsingTwoStacks queue = new QueueUsingTwoStacks();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        System.out.println("Dequeued = " + queue.dequeue());
        System.out.println("Front = " + queue.peek());

        // 8. Generate All Valid Parentheses (Recursion + Backtracking)
        int pairs = 3;
        List<String> validParens = generateParentheses(pairs);
        System.out.println("Valid Parentheses (N=" + pairs + ") : " + validParens);

        // 9. Coin Change – Count All Combinations (DP)
        int[] coins = {1, 2, 5};
        int amount = 5;
        System.out.println("Coin Change Combinations : " + countCoinCombinations(coins, amount));

        // 10. N-Queens Problem (Backtracking)
        int nQueens = 4;
        solveNQueens(nQueens);
    }

    private static boolean isHappyNumber(int n) {
        Set<Integer> seen = new HashSet<>();
        while (n != 1 && !seen.contains(n)) {
            seen.add(n);
            int sum = 0;
            while (n > 0) {
                int digit = n % 10;
                sum += digit * digit;
                n /= 10;
            }
            n = sum;
        }
        return n == 1;
    }

    private static List<Integer> findUnion(int[] a, int[] b) {
        Set<Integer> unionSet = new LinkedHashSet<>();
        for (int val : a) {
            unionSet.add(val);
        }
        for (int val : b) {
            unionSet.add(val);
        }
        return new ArrayList<>(unionSet);
    }

    private static int maxDifference(int[] arr) {
        if (arr == null || arr.length < 2) {
            return 0;
        }
        int minSoFar = arr[0];
        int maxDiff = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] - minSoFar > maxDiff) {
                maxDiff = arr[i] - minSoFar;
            }
            if (arr[i] < minSoFar) {
                minSoFar = arr[i];
            }
        }
        return Math.max(0, maxDiff);
    }

    private static boolean isValidPassword(String pwd) {
        if (pwd == null || pwd.length() < 8) {
            return false;
        }
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (int i = 0; i < pwd.length(); i++) {
            char ch = pwd.charAt(i);
            if (Character.isWhitespace(ch)) {
                return false;
            }
            if (Character.isUpperCase(ch)) {
                hasUpper = true;
            } else if (Character.isLowerCase(ch)) {
                hasLower = true;
            } else if (Character.isDigit(ch)) {
                hasDigit = true;
            } else {
                hasSpecial = true;
            }
        }
        return hasUpper && hasLower && hasDigit && hasSpecial;
    }

    private static String minWindow(String s, String t) {
        if (s == null || t == null || s.length() < t.length() || t.isEmpty()) {
            return "No Window";
        }
        Map<Character, Integer> targetFreq = new HashMap<>();
        for (int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i);
            targetFreq.put(ch, targetFreq.getOrDefault(ch, 0) + 1);
        }

        Map<Character, Integer> windowFreq = new HashMap<>();
        int required = targetFreq.size();
        int formed = 0;
        int left = 0;
        int minLen = Integer.MAX_VALUE;
        int bestLeft = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            windowFreq.put(ch, windowFreq.getOrDefault(ch, 0) + 1);

            if (targetFreq.containsKey(ch) && windowFreq.get(ch).intValue() == targetFreq.get(ch).intValue()) {
                formed++;
            }

            while (left <= right && formed == required) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    bestLeft = left;
                }
                char leftChar = s.charAt(left);
                windowFreq.put(leftChar, windowFreq.get(leftChar) - 1);
                if (targetFreq.containsKey(leftChar) && windowFreq.get(leftChar) < targetFreq.get(leftChar)) {
                    formed--;
                }
                left++;
            }
        }
        return minLen == Integer.MAX_VALUE ? "No Window" : s.substring(bestLeft, bestLeft + minLen);
    }

    static class QueueUsingTwoStacks {
        private final Stack<Integer> inStack = new Stack<>();
        private final Stack<Integer> outStack = new Stack<>();

        public void enqueue(int x) {
            inStack.push(x);
        }

        public int dequeue() {
            shiftStacks();
            return outStack.pop();
        }

        public int peek() {
            shiftStacks();
            return outStack.peek();
        }

        public boolean isEmpty() {
            return inStack.isEmpty() && outStack.isEmpty();
        }

        private void shiftStacks() {
            if (outStack.isEmpty()) {
                while (!inStack.isEmpty()) {
                    outStack.push(inStack.pop());
                }
            }
        }
    }

    private static List<String> generateParentheses(int n) {
        List<String> result = new ArrayList<>();
        backtrackParens(result, new StringBuilder(), 0, 0, n);
        return result;
    }

    private static void backtrackParens(List<String> result, StringBuilder current, int open, int close, int max) {
        if (current.length() == max * 2) {
            result.add(current.toString());
            return;
        }
        if (open < max) {
            current.append('(');
            backtrackParens(result, current, open + 1, close, max);
            current.deleteCharAt(current.length() - 1);
        }
        if (close < open) {
            current.append(')');
            backtrackParens(result, current, open, close + 1, max);
            current.deleteCharAt(current.length() - 1);
        }
    }

    private static long countCoinCombinations(int[] coins, int amount) {
        long[] dp = new long[amount + 1];
        dp[0] = 1;
        for (int coin : coins) {
            for (int amt = coin; amt <= amount; amt++) {
                dp[amt] += dp[amt - coin];
            }
        }
        return dp[amount];
    }

    private static void solveNQueens(int n) {
        char[][] board = new char[n][n];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                board[r][c] = '.';
            }
        }
        List<List<String>> solutions = new ArrayList<>();
        placeQueen(0, n, board, solutions);

        if (solutions.isEmpty()) {
            System.out.println("No Solution");
        } else {
            for (List<String> sol : solutions) {
                for (String row : sol) {
                    System.out.println(row);
                }
                System.out.println();
            }
        }
        System.out.println("Total Solutions = " + solutions.size());
    }

    private static void placeQueen(int row, int n, char[][] board, List<List<String>> solutions) {
        if (row == n) {
            List<String> snapshot = new ArrayList<>();
            for (int r = 0; r < n; r++) {
                snapshot.add(new String(board[r]));
            }
            solutions.add(snapshot);
            return;
        }
        for (int col = 0; col < n; col++) {
            if (isSafeQueen(row, col, n, board)) {
                board[row][col] = 'Q';
                placeQueen(row + 1, n, board, solutions);
                board[row][col] = '.';
            }
        }
    }

    private static boolean isSafeQueen(int row, int col, int n, char[][] board) {
        for (int r = 0; r < row; r++) {
            if (board[r][col] == 'Q') {
                return false;
            }
        }
        for (int r = row - 1, c = col - 1; r >= 0 && c >= 0; r--, c--) {
            if (board[r][c] == 'Q') {
                return false;
            }
        }
        for (int r = row - 1, c = col + 1; r >= 0 && c < n; r--, c++) {
            if (board[r][c] == 'Q') {
                return false;
            }
        }
        return true;
    }
}