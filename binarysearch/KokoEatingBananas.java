package binarysearch;

/*
LeetCode 875. Koko Eating Bananas

Koko has n piles of bananas; the ith pile has piles[i] bananas. The guards come back in h hours.
Each hour she picks one pile and eats k bananas from it. If the pile has fewer than k, she eats all of
them and does not eat any more during that hour.
Return the minimum integer k such that she can eat all the bananas within h hours.

Example 1:

Input: piles = [3,6,7,11], h = 8
Output: 4
Example 2:

Input: piles = [30,11,23,4,20], h = 5
Output: 30
Example 3:

Input: piles = [30,11,23,4,20], h = 6
Output: 23

Approach: Binary search on the answer (the speed), not on the array.
Slow speeds fail and fast speeds work: no, no, no, YES, YES, YES. We need the first YES.
Search from 1 to the biggest pile, because going faster than the biggest pile saves no time.
If mid works, save it and look left for a slower speed. If not, look right.
Hours for one pile = pile / speed, plus 1 more hour if any bananas are left over.

Time: O(n log m) - n piles checked for each speed tried, m = biggest pile
Space: O(1)
 */
public class KokoEatingBananas {

    static int minEatingSpeed(int[] piles, int h) {
        if (h == 0 || piles.length == 0)
            return -1;

        int low = 1;
        int high = findMax(piles);
        int ans = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            long hours = hoursNeeded(piles, mid);
            if (hours <= h) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    static int findMax(int[] piles) {
        int i = 1;
        int max = piles[0];
        while (i < piles.length) {
            if (max < piles[i])
                max = piles[i];
            i++;
        }
        return max;
    }

    static long hoursNeeded(int[] piles, int speed) {
        long hours = 0;
        for (int i = 0; i < piles.length; i++) {
            hours += piles[i] / speed;
            if (piles[i] % speed != 0)
                hours += 1;
        }
        return hours;
    }

    public static void main(String[] args) {
        System.out.println(minEatingSpeed(new int[] { 3, 6, 7, 11 }, 8)); // 4
        System.out.println(minEatingSpeed(new int[] { 30, 11, 23, 4, 20 }, 5)); // 30
        System.out.println(minEatingSpeed(new int[] { 30, 11, 23, 4, 20 }, 6)); // 23
    }
}
