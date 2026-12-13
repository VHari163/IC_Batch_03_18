import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SET_F {
    public static void main(String[] args) {

        // 1. Count the Number of Factors
        int n1 = 12;
        int factorCount = 0;
        for (int i = 1; i * i <= n1; i++) {
            if (n1 % i == 0) {
                if (i * i == n1) {
                    factorCount += 1;
                } else {
                    factorCount += 2;
                }
            }
        }
        System.out.println("Number of Factors (" + n1 + ") : " + factorCount);

        // 2. Neon Number
        int n2 = 9;
        int sq = n2 * n2;
        int digitSum = 0;
        while (sq > 0) {
            digitSum += sq % 10;
            sq /= 10;
        }
        if (digitSum == n2) {
            System.out.println("Neon Number");
        } else {
            System.out.println("Not Neon Number");
        }

        // 3. Separate Positive, Negative and Zero
        int[] signArr = {1, -2, 0, 3, -4, 0};
        int pos = 0, neg = 0, zero = 0;
        for (int val : signArr) {
            if (val > 0) {
                pos++;
            } else if (val < 0) {
                neg++;
            } else {
                zero++;
            }
        }
        System.out.println("Positive = " + pos + ", Negative = " + neg + ", Zero = " + zero);

        // 4. Find Equilibrium Index
        int[] eqArr = {1, 3, 5, 2, 2};
        System.out.println("Equilibrium Index : " + findEquilibriumIndex(eqArr));

        // 5. Check String Rotation
        String strA = "abcde";
        String strB = "cdeab";
        System.out.println("String Rotation : " + (isRotation(strA, strB) ? "Rotation" : "Not Rotation"));

        // 6. Find All Permutations of a String (Recursion)
        String permStr = "abc";
        List<String> perms = new ArrayList<>();
        generatePermutations(permStr.toCharArray(), 0, perms);
        System.out.println("Permutations (" + permStr + ") : " + String.join(", ", perms));

        // 7. Sort an Array by Frequency (ascending freq, then ascending value)
        int[] freqArr = {4, 4, 1, 2, 2, 2, 3};
        System.out.println("Sorted by Frequency : " + Arrays.toString(sortArrayByFrequency(freqArr)));

        // 8. Longest Subarray with Equal 0s and 1s (using HashMap)
        int[] binArr = {0, 1, 0, 1, 1, 0};
        System.out.println("Longest Equal 0s & 1s : " + findMaxLengthEqual01(binArr));

        // 9. Find the Median of Two Sorted Arrays (O(log(min(m,n))))
        int[] medA = {1, 3};
        int[] medB = {2};
        System.out.println("Median : " + findMedianSortedArrays(medA, medB));

        // 10. Maximum Product Subarray
        int[] prodSubArr = {2, 3, -2, 4};
        System.out.println("Maximum Product Subarray : " + maxProduct(prodSubArr));
    }

    private static int findEquilibriumIndex(int[] arr) {
        int totalSum = 0;
        for (int val : arr) {
            totalSum += val;
        }
        int leftSum = 0;
        for (int i = 0; i < arr.length; i++) {
            int rightSum = totalSum - leftSum - arr[i];
            if (leftSum == rightSum) {
                return i;
            }
            leftSum += arr[i];
        }
        return -1;
    }

    private static boolean isRotation(String s1, String s2) {
        if (s1 == null || s2 == null || s1.length() != s2.length()) {
            return false;
        }
        String doubled = s1 + s1;
        return doubled.contains(s2);
    }

    private static void generatePermutations(char[] chars, int idx, List<String> result) {
        if (idx == chars.length) {
            result.add(new String(chars));
            return;
        }
        for (int i = idx; i < chars.length; i++) {
            swap(chars, idx, i);
            generatePermutations(chars, idx + 1, result);
            swap(chars, idx, i); // Backtrack
        }
    }

    private static void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    private static int[] sortArrayByFrequency(int[] arr) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        List<Integer> list = new ArrayList<>();
        for (int val : arr) {
            freqMap.put(val, freqMap.getOrDefault(val, 0) + 1);
            list.add(val);
        }

        Collections.sort(list, (a, b) -> {
            int freqComp = Integer.compare(freqMap.get(a), freqMap.get(b));
            if (freqComp != 0) {
                return freqComp;
            }
            return Integer.compare(a, b);
        });

        int[] res = new int[arr.length];
        for (int i = 0; i < list.size(); i++) {
            res[i] = list.get(i);
        }
        return res;
    }

    private static int findMaxLengthEqual01(int[] nums) {
        Map<Integer, Integer> prefixIndexMap = new HashMap<>();
        prefixIndexMap.put(0, -1);

        int sum = 0;
        int maxLen = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += (nums[i] == 0) ? -1 : 1;
            if (prefixIndexMap.containsKey(sum)) {
                maxLen = Math.max(maxLen, i - prefixIndexMap.get(sum));
            } else {
                prefixIndexMap.put(sum, i);
            }
        }
        return maxLen;
    }

    private static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }
        int m = nums1.length;
        int n = nums2.length;
        int low = 0, high = m;

        while (low <= high) {
            int cut1 = low + (high - low) / 2;
            int cut2 = (m + n + 1) / 2 - cut1;

            int left1 = (cut1 == 0) ? Integer.MIN_VALUE : nums1[cut1 - 1];
            int left2 = (cut2 == 0) ? Integer.MIN_VALUE : nums2[cut2 - 1];
            int right1 = (cut1 == m) ? Integer.MAX_VALUE : nums1[cut1];
            int right2 = (cut2 == n) ? Integer.MAX_VALUE : nums2[cut2];

            if (left1 <= right2 && left2 <= right1) {
                if ((m + n) % 2 == 0) {
                    return (Math.max(left1, left2) + Math.min(right1, right2)) / 2.0;
                } else {
                    return Math.max(left1, left2);
                }
            } else if (left1 > right2) {
                high = cut1 - 1;
            } else {
                low = cut1 + 1;
            }
        }
        return 0.0;
    }

    private static int maxProduct(int[] nums) {
        int maxProd = nums[0];
        int minProd = nums[0];
        int ans = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int curr = nums[i];
            if (curr < 0) {
                int temp = maxProd;
                maxProd = minProd;
                minProd = temp;
            }
            maxProd = Math.max(curr, maxProd * curr);
            minProd = Math.min(curr, minProd * curr);
            ans = Math.max(ans, maxProd);
        }
        return ans;
    }
}