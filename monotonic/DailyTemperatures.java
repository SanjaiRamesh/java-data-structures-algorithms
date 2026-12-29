package monotonic;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/*
Given an array of integers temperatures represents the daily temperatures, return an array answer such that answer[i] is the number of days you have to wait after the ith day to get a warmer temperature. If there is no future day for which this is possible, keep answer[i] == 0 instead.



Example 1:

Input: temperatures = [73,74,75,71,69,72,76,73]
Output: [1,1,4,2,1,1,0,0]
Example 2:

Input: temperatures = [30,40,50,60]
Output: [1,1,1,0]
Example 3:

Input: temperatures = [30,60,90]
Output: [1,1,0]

Approach: Monotonic stack. The stack holds the day numbers still waiting for a warmer day, coldest on top.
Each new day removes every colder day from the top; the wait is today - that day. Then today is pushed.
Days left in the stack never get a warmer day, so their answer stays 0. An equal temperature is not warmer.

Time: O(n) - each day is pushed once and popped at most once
Space: O(n) - if every day is colder than the last, all days stay in the stack
 */
public class DailyTemperatures {

    public int[] dailyTemperatures(int[] num) {
        int n = num.length;
        int[] ans = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && num[stack.peek()] < num[i]) {
                int day = stack.pop();
                ans[day] = i - day;
            }
            stack.push(i);
        }

        return ans;
    }

    public static void main(String[] args) {
        DailyTemperatures obj = new DailyTemperatures();
        System.out.println(Arrays.toString(obj.dailyTemperatures(new int[] { 73, 74, 75, 71, 69, 72, 76, 73 }))); // [1, 1, 4, 2, 1, 1, 0, 0]
        System.out.println(Arrays.toString(obj.dailyTemperatures(new int[] { 30, 40, 50, 60 }))); // [1, 1, 1, 0]
        System.out.println(Arrays.toString(obj.dailyTemperatures(new int[] { 50, 40, 30 }))); // [0, 0, 0]
        System.out.println(Arrays.toString(obj.dailyTemperatures(new int[] { 70, 70, 71 }))); // [2, 1, 0]
    }
}
