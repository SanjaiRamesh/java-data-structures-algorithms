package slidingwindow;

/*

Approach: Sliding window. Expand right and multiply. While product >= k,
divide by nums[left] and move left. Each step adds right - left + 1,
the number of valid subarrays ending at right.
If k <= 1 the answer is 0, since the smallest product is 1.

Time: O(n) - left and right each move at most n times in total
Space: O(1)

Given an array of positive integers nums and an integer k, return the number of subarrays where the product of all the elements in the subarray is strictly less than k.

For example, given the input nums = [10, 5, 2, 6], k = 100, the answer is 8. The subarrays with products less than k are:

[10], [5], [2], [6], [10, 5], [5, 2], [2, 6], [5, 2, 6]
 */
public class NumSubarrayProductLessThanK {

    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int ans = 0;
        int product = 1;
        int left = 0, right = 0;
        if (k <= 1)
            return 0;
        while (right < nums.length) {
            product *= nums[right];

            while (product >= k) {
                product /= nums[left];
                left++;
            }

            ans += right - left + 1;
            right++;

        }
        return ans;
    }

    public static void main(String[] args) {
        NumSubarrayProductLessThanK obj = new NumSubarrayProductLessThanK();
        System.out.println(obj.numSubarrayProductLessThanK(new int[] { 1, 1, 1 }, 1));
        System.out.println(obj.numSubarrayProductLessThanK(new int[] { 10, 5, 2, 6 }, 100));

    }
}
