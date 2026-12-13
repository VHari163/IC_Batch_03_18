import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class SET_E {
    public static void main(String[] args) {

        // 1. Count Even and Odd Digits
        int num1 = 123456;
        int temp1 = Math.abs(num1);
        int evenCount = 0;
        int oddCount = 0;
        if (temp1 == 0) {
            evenCount = 1;
        } else {
            while (temp1 > 0) {
                int digit = temp1 % 10;
                if (digit % 2 == 0) {
                    evenCount++;
                } else {
                    oddCount++;
                }
                temp1 /= 10;
            }
        }
        System.out.println("Even Digits : " + evenCount + ", Odd Digits : " + oddCount);

        // 2. Strong Number
        int num2 = 145;
        int temp2 = num2;
        int factSum = 0;
        while (temp2 > 0) {
            int digit = temp2 % 10;
            factSum += factorial(digit);
            temp2 /= 10;
        }
        if (num2 > 0 && factSum == num2) {
            System.out.println("Strong Number");
        } else {
            System.out.println("Not Strong Number");
        }

        // 3. Find the Greatest and Smallest Element (without built-in methods)
        int[] mmArr = {10, 5, 20, 8, 15};
        int smallest = mmArr[0];
        int greatest = mmArr[0];
        for (int i = 1; i < mmArr.length; i++) {
            if (mmArr[i] < smallest) {
                smallest = mmArr[i];
            }
            if (mmArr[i] > greatest) {
                greatest = mmArr[i];
            }
        }
        System.out.println("Smallest = " + smallest + ", Greatest = " + greatest);

        // 4. Find Pairs with a Given Difference
        int[] diffArr = {1, 5, 3, 4, 2};
        int diff = 2;
        System.out.print("Pairs with diff " + diff + " : ");
        printPairsWithDiff(diffArr, diff);
        System.out.println();

        // 5. Reverse Words in a Sentence
        String sentence5 = "Java is powerful";
        String[] words5 = sentence5.trim().split("\\s+");
        StringBuilder revSentence = new StringBuilder();
        for (int i = words5.length - 1; i >= 0; i--) {
            revSentence.append(words5[i]);
            if (i > 0) {
                revSentence.append(" ");
            }
        }
        System.out.println("Reversed Words : " + revSentence.toString());

        // 6. Find the Longest Word
        String sentence6 = "Java programming language";
        String[] words6 = sentence6.trim().split("\\s+");
        String longestWord = words6.length > 0 ? words6[0] : "";
        for (int i = 1; i < words6.length; i++) {
            if (words6[i].length() > longestWord.length()) {
                longestWord = words6[i];
            }
        }
        System.out.println("Longest Word : " + longestWord);

        // 7. Sort Characters by Frequency (descending freq, then alphabetical)
        String str7 = "programming";
        System.out.println("Sorted by Frequency : " + sortByFrequency(str7));

        // 8. Find the Intersection of Two Arrays (using HashSet)
        int[] interA = {1, 2, 2, 3, 4};
        int[] interB = {2, 3, 5};
        System.out.println("Intersection : " + findIntersection(interA, interB));

        // 9. Find the Kth Largest Distinct Element (without sorting entire array)
        int[] kthArr = {3, 2, 1, 5, 6, 4};
        int k = 2;
        System.out.println("Kth Largest (" + k + ") : " + findKthLargestDistinct(kthArr, k));

        // 10. Count Inversions in an Array (Merge Sort)
        int[] invArr = {2, 4, 1, 3, 5};
        System.out.println("Inversion Count : " + countInversions(invArr));
    }

    private static int factorial(int n) {
        int res = 1;
        for (int i = 2; i <= n; i++) {
            res *= i;
        }
        return res;
    }

    private static void printPairsWithDiff(int[] arr, int diff) {
        int[] sorted = Arrays.copyOf(arr, arr.length);
        Arrays.sort(sorted);
        int i = 0, j = 1;
        boolean first = true;
        while (i < sorted.length && j < sorted.length) {
            if (i == j) {
                j++;
                continue;
            }
            int currentDiff = sorted[j] - sorted[i];
            if (currentDiff == diff) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print("(" + sorted[i] + "," + sorted[j] + ")");
                first = false;
                i++;
                j++;
            } else if (currentDiff < diff) {
                j++;
            } else {
                i++;
            }
        }
    }

    private static String sortByFrequency(String s) {
        Map<Character, Integer> freqMap = new HashMap<>();
        for (char ch : s.toCharArray()) {
            freqMap.put(ch, freqMap.getOrDefault(ch, 0) + 1);
        }

        List<Character> chars = new ArrayList<>(freqMap.keySet());
        Collections.sort(chars, (a, b) -> {
            int freqCompare = Integer.compare(freqMap.get(b), freqMap.get(a));
            if (freqCompare != 0) {
                return freqCompare;
            }
            return Character.compare(a, b);
        });

        StringBuilder sb = new StringBuilder();
        for (char ch : chars) {
            int count = freqMap.get(ch);
            for (int c = 0; c < count; c++) {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    private static List<Integer> findIntersection(int[] a, int[] b) {
        Set<Integer> setA = new HashSet<>();
        for (int val : a) {
            setA.add(val);
        }
        Set<Integer> resultSet = new HashSet<>();
        List<Integer> resultList = new ArrayList<>();
        for (int val : b) {
            if (setA.contains(val) && !resultSet.contains(val)) {
                resultSet.add(val);
                resultList.add(val);
            }
        }
        return resultList;
    }

    private static int findKthLargestDistinct(int[] arr, int k) {
        Set<Integer> distinct = new HashSet<>();
        for (int val : arr) {
            distinct.add(val);
        }
        if (k <= 0 || k > distinct.size()) {
            return -1;
        }
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int val : distinct) {
            minHeap.offer(val);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        return minHeap.peek();
    }

    private static long countInversions(int[] arr) {
        if (arr.length < 2) {
            return 0;
        }
        int[] copy = Arrays.copyOf(arr, arr.length);
        return mergeSortAndCount(copy, 0, copy.length - 1);
    }

    private static long mergeSortAndCount(int[] arr, int left, int right) {
        if (left >= right) {
            return 0;
        }
        int mid = left + (right - left) / 2;
        long inv = 0;
        inv += mergeSortAndCount(arr, left, mid);
        inv += mergeSortAndCount(arr, mid + 1, right);
        inv += mergeAndCount(arr, left, mid, right);
        return inv;
    }

    private static long mergeAndCount(int[] arr, int left, int mid, int right) {
        int[] leftPart = Arrays.copyOfRange(arr, left, mid + 1);
        int[] rightPart = Arrays.copyOfRange(arr, mid + 1, right + 1);

        int i = 0, j = 0, k = left;
        long inversions = 0;

        while (i < leftPart.length && j < rightPart.length) {
            if (leftPart[i] <= rightPart[j]) {
                arr[k++] = leftPart[i++];
            } else {
                arr[k++] = rightPart[j++];
                inversions += (leftPart.length - i);
            }
        }
        while (i < leftPart.length) {
            arr[k++] = leftPart[i++];
        }
        while (j < rightPart.length) {
            arr[k++] = rightPart[j++];
        }
        return inversions;
    }
}