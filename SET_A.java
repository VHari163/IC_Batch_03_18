import java.util.Arrays;

public class SET_A {
    public static void main(String[] args) {

        // 1. Reverse a Number (without converting to String)
        int a = 12345;
        int num = 0;
        System.out.println("Original number : " + a);
        while (a > 0) {
            int digit = a % 10;
            num = num * 10 + digit;
            a = a / 10;
        }
        System.out.println("Reversed Number : " + num);

        // 2. Palindrome Number
        int a1 = 1221;
        int temp = a1;
        int num1 = 0;
        System.out.println("Original number : " + a1);
        while (a1 > 0) {
            int digit1 = a1 % 10;
            num1 = num1 * 10 + digit1;
            a1 = a1 / 10;
        }
        System.out.println("Reversed Number : " + num1);
        if (temp == num1) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }

        // 3. Prime Numbers in a Range
        int start = 10;
        int end = 30;
        for (int i = start; i <= end; i++) {
            if (i < 2) {
                continue;
            }
            boolean isPrime = true;
            for (int j = 2; j * j <= i; j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.print(i + " ");
            }
        }
        System.out.println();

        // 4. Armstrong Number
        int a2 = 153;
        int tem = a2;
        int count = 0;
        while (a2 > 0) {
            count++;
            a2 = a2 / 10;
        }
        int sum = 0;
        int original = tem;
        while (tem > 0) {
            int digit = tem % 10;
            int power = 1;
            for (int i = 1; i <= count; i++) {
                power = power * digit;
            }
            sum = sum + power;
            tem = tem / 10;
        }
        if (sum == original) {
            System.out.println("Armstrong");
        } else {
            System.out.println("Not Armstrong");
        }

        // 5. Second Largest Distinct Element (without sorting)
        int[] arr = {10, 20, 5, 8, 30};
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            } else if (arr[i] > secondLargest && arr[i] != largest) {
                secondLargest = arr[i];
            }
        }
        System.out.println("Largest : " + largest);
        System.out.println("Second Largest : " + secondLargest);

        // 6. Remove Duplicates (without additional collections)
        int[] dupArr = {1, 2, 2, 3, 4, 4, 5};
        int[] uniqueTemp = new int[dupArr.length];
        int uniqueCount = 0;
        for (int i = 0; i < dupArr.length; i++) {
            boolean isDuplicate = false;
            for (int j = 0; j < uniqueCount; j++) {
                if (dupArr[i] == uniqueTemp[j]) {
                    isDuplicate = true;
                    break;
                }
            }
            if (!isDuplicate) {
                uniqueTemp[uniqueCount] = dupArr[i];
                uniqueCount++;
            }
        }
        int[] uniqueResult = Arrays.copyOf(uniqueTemp, uniqueCount);
        System.out.println("Without Duplicates : " + Arrays.toString(uniqueResult));

        // 7. Character Frequency
        String strFreq = "banana";
        int[] freq = new int[256];
        boolean[] printed = new boolean[256];
        for (int i = 0; i < strFreq.length(); i++) {
            char ch = strFreq.charAt(i);
            freq[ch]++;
        }
        boolean firstPrinted = true;
        for (int i = 0; i < strFreq.length(); i++) {
            char ch = strFreq.charAt(i);
            if (!printed[ch]) {
                if (!firstPrinted) {
                    System.out.print(", ");
                }
                System.out.print(ch + "=" + freq[ch]);
                printed[ch] = true;
                firstPrinted = false;
            }
        }
        System.out.println();

        // 8. Anagram Strings (ignore spaces and letter case)
        String s1 = "Dormitory";
        String s2 = "Dirty room";
        String clean1 = s1.replaceAll("\\s+", "").toLowerCase();
        String clean2 = s2.replaceAll("\\s+", "").toLowerCase();

        boolean isAnagram = true;
        if (clean1.length() != clean2.length()) {
            isAnagram = false;
        } else {
            int[] alphaCount = new int[256];
            for (int i = 0; i < clean1.length(); i++) {
                alphaCount[clean1.charAt(i)]++;
                alphaCount[clean2.charAt(i)]--;
            }
            for (int i = 0; i < 256; i++) {
                if (alphaCount[i] != 0) {
                    isAnagram = false;
                    break;
                }
            }
        }
        System.out.println(isAnagram ? "Anagram" : "Not Anagram");

        // 9. Subarray with Given Sum (positive integers)
        int[] subArr = {1, 2, 3, 7, 5};
        int target = 12;
        int left = 0;
        int currentSum = 0;
        boolean foundSubarray = false;

        for (int right = 0; right < subArr.length; right++) {
            currentSum += subArr[right];
            while (currentSum > target && left <= right) {
                currentSum -= subArr[left];
                left++;
            }
            if (currentSum == target) {
                int[] subResult = Arrays.copyOfRange(subArr, left, right + 1);
                System.out.println("Subarray : " + Arrays.toString(subResult));
                foundSubarray = true;
                break;
            }
        }
        if (!foundSubarray) {
            System.out.println("No subarray found");
        }

        // 10. Longest Substring Without Repeating Characters
        String subStrInput = "abcabcbb";
        int[] lastIndex = new int[256];
        Arrays.fill(lastIndex, -1);
        int startIdx = 0;
        int maxLen = 0;

        for (int endIdx = 0; endIdx < subStrInput.length(); endIdx++) {
            char ch = subStrInput.charAt(endIdx);
            if (lastIndex[ch] >= startIdx) {
                startIdx = lastIndex[ch] + 1;
            }
            lastIndex[ch] = endIdx;
            int currentLen = endIdx - startIdx + 1;
            if (currentLen > maxLen) {
                maxLen = currentLen;
            }
        }
        System.out.println("Longest Substring Length : " + maxLen);
    }
}