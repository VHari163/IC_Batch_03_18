import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class SET_B {
    public static void main(String[] args) {

        // 1. Sum of Digits Until Single Digit
        int n1 = 9875;
        int temp1 = n1;
        while (temp1 >= 10) {
            int sum = 0;
            while (temp1 > 0) {
                sum += temp1 % 10;
                temp1 /= 10;
            }
            temp1 = sum;
        }
        System.out.println("Single Digit Sum (" + n1 + ") : " + temp1);

        // 2. Perfect Number
        int n2 = 28;
        int divisorSum = 0;
        for (int i = 1; i <= n2 / 2; i++) {
            if (n2 % i == 0) {
                divisorSum += i;
            }
        }
        if (n2 > 0 && divisorSum == n2) {
            System.out.println("Perfect Number");
        } else {
            System.out.println("Not Perfect Number");
        }

        // 3. Array Rotation (Right by K positions)
        
        int[] arr = {1, 2, 3, 4, 5};
        int k = 2;
        k = k % arr.length;
        for(int j = 1; j <= k; j++) {
            int temp = arr[0];
            for(int i = 0; i < arr.length - 1; i++) {
                arr[i] = arr[i + 1];
            }
            arr[arr.length - 1] = temp;
        }
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        // 4. Missing Number (distinct numbers from 1 to N)
        int[] missArr = {2, 3, 4, 5};
        int n4 = missArr.length + 1;
        int expectedSum = n4 * (n4 + 1) / 2;
        int actualSum = 0;
        for (int i = 0; i < missArr.length; i++) {
            actualSum += missArr[i];
        }
        int missingNumber = expectedSum - actualSum;
        System.out.println("Missing Number : " + missingNumber);

        // 5. Move Zeros to End (preserving relative order)
        int[] zeroArr = {0, 1, 0, 3, 12};
        int insertPos = 0;
        for (int i = 0; i < zeroArr.length; i++) {
            if (zeroArr[i] != 0) {
                zeroArr[insertPos] = zeroArr[i];
                insertPos++;
            }
        }
        while (insertPos < zeroArr.length) {
            zeroArr[insertPos] = 0;
            insertPos++;
        }
        System.out.println("Moved Zeros : " + Arrays.toString(zeroArr));

        // 6. First Non-Repeating Character
        String str6 = "swiss";
        int[] charCount = new int[256];
        for (int i = 0; i < str6.length(); i++) {
            charCount[str6.charAt(i)]++;
        }
        char firstUnique = '\0';
        for (int i = 0; i < str6.length(); i++) {
            char ch = str6.charAt(i);
            if (charCount[ch] == 1) {
                firstUnique = ch;
                break;
            }
        }
        System.out.println("First Non-Repeating : " + (firstUnique != '\0' ? firstUnique : "None"));

        // 7. Merge Two Sorted Arrays (without built-in sorting)
        int[] a = {1, 3, 5};
        int[] b = {2, 4, 6};
        int[] merged = new int[a.length + b.length];
        int i = 0, j = 0, idx = 0;
        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) {
                merged[idx++] = a[i++];
            } else {
                merged[idx++] = b[j++];
            }
        }
        while (i < a.length) {
            merged[idx++] = a[i++];
        }
        while (j < b.length) {
            merged[idx++] = b[j++];
        }
        System.out.println("Merged Sorted Array : " + Arrays.toString(merged));

        // 8. Two Sum Problem (using HashMap)
        int[] twoSumArr = {2, 7, 11, 15};
        int target = 9;
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] ansIndices = {-1, -1};
        for (int idx2 = 0; idx2 < twoSumArr.length; idx2++) {
            int complement = target - twoSumArr[idx2];
            if (map.containsKey(complement)) {
                ansIndices[0] = map.get(complement);
                ansIndices[1] = idx2;
                break;
            }
            map.put(twoSumArr[idx2], idx2);
        }
        System.out.println("Two Sum Indices : " + Arrays.toString(ansIndices));

        // 9. Maximum Subarray Sum (Kadane's Algorithm)
        int[] kadaneArr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int maxSoFar = kadaneArr[0];
        int currentMax = kadaneArr[0];
        for (int idx3 = 1; idx3 < kadaneArr.length; idx3++) {
            currentMax = Math.max(kadaneArr[idx3], currentMax + kadaneArr[idx3]);
            maxSoFar = Math.max(maxSoFar, currentMax);
        }
        System.out.println("Maximum Subarray Sum : " + maxSoFar);

        // 10. Longest Consecutive Sequence (using HashSet)
        int[] seqArr = {100, 4, 200, 1, 3, 2};
        HashSet<Integer> numSet = new HashSet<>();
        for (int val : seqArr) {
            numSet.add(val);
        }
        int longestStreak = 0;
        for (int val : numSet) {
            if (!numSet.contains(val - 1)) {
                int currentNum = val;
                int currentStreak = 1;
                while (numSet.contains(currentNum + 1)) {
                    currentNum++;
                    currentStreak++;
                }
                if (currentStreak > longestStreak) {
                    longestStreak = currentStreak;
                }
            }
        }
        System.out.println("Longest Consecutive Sequence : " + longestStreak);
    }

    private static void reverseArray(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}