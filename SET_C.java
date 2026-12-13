import java.util.Arrays;
import java.util.Stack;

public class SET_C {
    public static void main(String[] args) {

        // 1. Fibonacci Series Using Recursion
        int nFib = 5;
        System.out.print("Fibonacci (" + nFib + " terms) : ");
        for (int i = 0; i < nFib; i++) {
            System.out.print(fibonacci(i) + (i < nFib - 1 ? " " : ""));
        }
        System.out.println();

        // 2. GCD and LCM (Euclidean Algorithm)
        int num1 = 12, num2 = 18;
        int gcd = findGCD(num1, num2);
        int lcm = (num1 * num2) / gcd;
        System.out.println("GCD : " + gcd + ", LCM : " + lcm);

        // 3. Matrix Multiplication
        int[][] A = {
            {1, 2},
            {3, 4}
        };
        int[][] B = {
            {5, 6},
            {7, 8}
        };
        int rowsA = A.length;
        int colsA = A[0].length;
        int colsB = B[0].length;
        int[][] prodMatrix = new int[rowsA][colsB];

        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++) {
                    prodMatrix[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        System.out.println("Matrix Multiplication :");
        printMatrix(prodMatrix);

        // 4. Transpose and Symmetric Matrix
        int[][] mat = {
            {1, 2},
            {2, 1}
        };
        int rows = mat.length;
        int cols = mat[0].length;
        int[][] transpose = new int[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transpose[j][i] = mat[i][j];
            }
        }

        System.out.println("Transpose :");
        printMatrix(transpose);

        boolean isSymmetric = (rows == cols);
        for (int i = 0; i < rows && isSymmetric; i++) {
            for (int j = 0; j < cols; j++) {
                if (mat[i][j] != transpose[i][j]) {
                    isSymmetric = false;
                    break;
                }
            }
        }
        System.out.println("Symmetric : " + (isSymmetric ? "Yes" : "No"));

        // 5. String Compression
        String strComp = "aaabbccccd";
        StringBuilder compressed = new StringBuilder();
        int count = 1;
        for (int i = 1; i <= strComp.length(); i++) {
            if (i < strComp.length() && strComp.charAt(i) == strComp.charAt(i - 1)) {
                count++;
            } else {
                compressed.append(strComp.charAt(i - 1)).append(count);
                count = 1;
            }
        }
        System.out.println("Compressed String : " + compressed.toString());

        // 6. Balanced Parentheses (using Stack)
        String expr = "{[()]}";
        System.out.println("Parentheses (" + expr + ") : " + (isBalanced(expr) ? "Balanced" : "Not Balanced"));

        // 7. Majority Element (Boyer-Moore Voting Algorithm + Verification)
        int[] majArr = {3, 3, 4, 2, 3, 3, 3};
        int candidate = 0;
        int votes = 0;
        for (int val : majArr) {
            if (votes == 0) {
                candidate = val;
                votes = 1;
            } else if (val == candidate) {
                votes++;
            } else {
                votes--;
            }
        }
        int freqCount = 0;
        for (int val : majArr) {
            if (val == candidate) {
                freqCount++;
            }
        }
        if (freqCount > majArr.length / 2) {
            System.out.println("Majority Element : " + candidate);
        } else {
            System.out.println("No Majority Element");
        }

        // 8. Product of Array Except Self (without division)
        int[] prodArr = {1, 2, 3, 4};
        int nProd = prodArr.length;
        int[] result = new int[nProd];

        int leftProd = 1;
        for (int i = 0; i < nProd; i++) {
            result[i] = leftProd;
            leftProd *= prodArr[i];
        }

        int rightProd = 1;
        for (int i = nProd - 1; i >= 0; i--) {
            result[i] *= rightProd;
            rightProd *= prodArr[i];
        }
        System.out.println("Product Except Self : " + Arrays.toString(result));

        // 9. Search in Rotated Sorted Array (Binary Search)
        int[] rotSearchArr = {4, 5, 6, 7, 0, 1, 2};
        int target = 0;
        int foundIdx = searchRotated(rotSearchArr, target);
        System.out.println("Target Index : " + foundIdx);

        // 10. Longest Palindromic Substring
        String palInput = "babad";
        String longestPal = longestPalindrome(palInput);
        System.out.println("Longest Palindromic Substring : " + longestPal);
    }

    private static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    private static int findGCD(int a, int b) {
        while (b != 0) {
            int rem = a % b;
            a = b;
            b = rem;
        }
        return a;
    }

    private static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    private static boolean isBalanced(String expr) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')' || ch == '}' || ch == ']') {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if ((ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    private static int searchRotated(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) {
                return mid;
            }

            // Left half is sorted
            if (arr[low] <= arr[mid]) {
                if (target >= arr[low] && target < arr[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }
            // Right half is sorted
            else {
                if (target > arr[mid] && target <= arr[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }
        return -1;
    }

    private static String longestPalindrome(String s) {
        if (s == null || s.length() < 1) {
            return "";
        }
        int start = 0;
        int end = 0;

        for (int i = 0; i < s.length(); i++) {
            int len1 = expandAroundCenter(s, i, i);     // Odd length
            int len2 = expandAroundCenter(s, i, i + 1); // Even length
            int len = Math.max(len1, len2);
            if (len > end - start + 1) {
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }
        return s.substring(start, end + 1);
    }

    private static int expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }
}