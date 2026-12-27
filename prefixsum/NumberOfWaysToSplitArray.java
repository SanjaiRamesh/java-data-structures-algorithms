package prefixsum;

/*
Given an integer array nums, split it into a left part and a right part, both non-empty.
Return the number of splits where left sum >= right sum. Numbers can be negative.
Input: nums = [10,4,-8,7]
Output: 2

Approach (waysToSplitArray): Prefix sum. pSum[i] is the sum of nums[0..i], so pSum[n - 1] is the total.
For each split, left = pSum[i - 1] and right = total - left. Count it when left >= right.
The last split is before the last number, so the right part is never empty.
Sums use long because they can be bigger than an int.

Time: O(n) - one loop to build pSum and one to check the splits, so O(n + n) = O(n)
Space: O(n) - the pSum array stores n values
 */
public class NumberOfWaysToSplitArray {

    public int waysToSplitArray22(int[] nums) {
        int n = nums.length;

        long[] prefix = new long[n];
        prefix[0] = nums[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = nums[i] + prefix[i - 1];
        }

        int ans = 0;
        for (int i = 0; i < n - 1; i++) {
            long leftSection = prefix[i];
            long rightSection = prefix[n - 1] - prefix[i];
            if (leftSection >= rightSection) {
                ans++;
            }
        }

        return ans;
    }

    public int waysToSplitArray1(int[] nums) {
        int ans = 0;
        long leftSection = 0;
        long total = 0;

        for (int num: nums) {
            total += num;
        }

        for (int i = 0; i < nums.length - 1; i++) {
            leftSection += nums[i];
            long rightSection = total - leftSection;
            if (leftSection >= rightSection) {
                ans++;
            }
        }

        return ans;
    }

    public int waysToSplitArray(int[] num) {
        int n = num.length;
        if (n <= 1)
            return 0;

        long[] pSum = new long[n];
        pSum[0] = num[0];

        int i = 1;
        while (i < n) {
            pSum[i] = pSum[i - 1] + num[i];
            i++;
        }

        i = 1;
        int count = 0;
        while (i < n) {
            if (pSum[i - 1] >= pSum[n - 1] - pSum[i - 1])
                count++;
            i++;
        }

        return count;
    }

    public static void main(String[] args) {
        NumberOfWaysToSplitArray obj = new NumberOfWaysToSplitArray();
        System.out.println(obj.waysToSplitArray(new int[] { 10, 4, -8, 7 })); // 2
        System.out.println(obj.waysToSplitArray(new int[] { 2, 3, 1, 0 })); // 2
        System.out.println(obj.waysToSplitArray(new int[] { 1, 1 })); // 1
        System.out.println(obj.waysToSplitArray(new int[] { 2000000000, 2000000000, 1 })); // 1
    }

}
