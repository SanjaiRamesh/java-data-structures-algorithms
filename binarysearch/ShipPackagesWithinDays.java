package binarysearch;

/*
LeetCode 1011. Capacity To Ship Packages Within D Days

A conveyor belt has packages that must be shipped from one port to another within days days.
The ith package weighs weights[i]. Each day, the ship is loaded with packages in the order given.
Packages can't be reordered or split, and a day's load can't exceed the ship's capacity.
Return the smallest capacity that ships all the packages within days days.

Example 1:

Input: weights = [1,2,3,4,5,6,7,8,9,10], days = 5
Output: 15
Example 2:

Input: weights = [3,2,2,4,1,4], days = 3
Output: 6
Example 3:

Input: weights = [1,2,3,1,1], days = 4
Output: 3

Approach: Binary search on the answer (the capacity), not on the array.
Small capacities fail and big capacities work: no, no, no, YES, YES, YES. We need the first YES.
Search from the heaviest package (it must fit) to the sum of all weights (everything in one day).
If mid works, save it and look left for a smaller capacity. If not, look right.
Counting days: start on day 1 and load packages in order. If the next one doesn't fit, start a new day.
sum / capacity would be wrong here, because packages can't be split and leave unused space.

Time: O(n log m) - n packages checked for each capacity tried, m = sum of weights
Space: O(1)
 */
public class ShipPackagesWithinDays {

    static int shipWithinDays(int[] weight, int days) {
        int low = findMax(weight);
        int high = findSum(weight);
        int ans = high; // the sum always works as a capacity

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int spentDays = countDays(weight, mid);
            if (spentDays <= days) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    // capacity is never below the heaviest package, so every package fits on an empty ship
    static int countDays(int[] weight, int capacity) {
        int days = 1;
        int tempCapacity = capacity;
        for (int i = 0; i < weight.length; i++) {
            if (tempCapacity >= weight[i]) {
                tempCapacity -= weight[i];
            } else {
                days++;
                tempCapacity = capacity;
                tempCapacity -= weight[i];
            }
        }
        return days;
    }

    static int findMax(int[] weight) {
        int ans = Integer.MIN_VALUE;
        for (int i = 0; i < weight.length; i++) {
            ans = Math.max(ans, weight[i]);
        }
        return ans;
    }

    static int findSum(int[] weight) {
        int ans = 0;
        for (int i = 0; i < weight.length; i++) {
            ans += weight[i];
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(shipWithinDays(new int[] { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 }, 5)); // 15
        System.out.println(shipWithinDays(new int[] { 3, 2, 2, 4, 1, 4 }, 3)); // 6
        System.out.println(shipWithinDays(new int[] { 1, 2, 3, 1, 1 }, 4)); // 3
        System.out.println(shipWithinDays(new int[] { 3, 3, 3 }, 3)); // 3
        System.out.println(shipWithinDays(new int[] { 5 }, 1)); // 5
    }
}
