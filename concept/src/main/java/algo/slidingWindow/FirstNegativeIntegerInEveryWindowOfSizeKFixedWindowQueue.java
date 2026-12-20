package algo.slidingWindow;

import java.util.ArrayList;
import java.util.List;

/*Problem 2: First Negative Integer in Every Window of Size K (Fixed Window + Queue)
Problem Statement:In a log stream, negative numbers represent failed API latencies.
Given an array nums and window size k, return a List<Integer> containing the first negative integer 
in every contiguous window of size k. If a window has no negative integer, append 0.

Constraints:
1<=k<=nums.length<=10 power 5;
Expected: O(n) time O(k) space

Sample Input / Output:
Input:  nums = [12, -1, -7, 8, -15, 30, 16, 28], k = 3
Output: [-1, -1, -7, -15, -15, 0]
Explanation:
  [12, -1, -7] -> -1
  [-1, -7, 8]  -> -1
  [-7, 8, -15] -> -7
  [8, -15, 30] -> -15
  [-15, 30, 16]-> -15
  [30, 16, 28] -> 0
  
*/

public class FirstNegativeIntegerInEveryWindowOfSizeKFixedWindowQueue {

	// Approach:brute-force nested loop approach
	public static List<Integer> firstNegativeInWindow(int[] nums, int k) {
		List<Integer> firstNegNums = new ArrayList<>();
		
		if (nums == null || nums.length < k || k <= 0) {
            return firstNegNums;
        }

		for (int i = k; i <= nums.length; i++) {
			boolean found = false;
			for (int j = i - k; j < i; j++) {
				if (nums[j] < 0) {
					firstNegNums.add(nums[j]);
					found=true;
					break;
				}
			}
			// 2. add 0 if no negative exists
			if (!found) {                        
	            firstNegNums.add(0);
	        }
		}

		return firstNegNums;
	}
	
	public static List<Integer> firstNegativeInWindowTwoPointerfirstNegIdx(int[] nums, int k) {
        List<Integer> result = new ArrayList<>();
        if (nums == null || nums.length < k || k <= 0) {
            return result;
        }

        int firstNegIdx = 0;

        // Slide the window starting at index i (end is i + k - 1)
        for (int i = 0; i <= nums.length - k; i++) {
            // Advance firstNegIdx until it is inside the current window [i .. i + k - 1]
            // AND points to a negative number (or passes the end of the window)
            while (firstNegIdx < i + k && (firstNegIdx < i || nums[firstNegIdx] >= 0)) {
                firstNegIdx++;
            }

            if (firstNegIdx < i + k) {
                result.add(nums[firstNegIdx]);
            } else {
                result.add(0);
            }
        }

        return result;
    }
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int nums[] = { 12, -1, -7, 8, -15, 30, 16, 28 };
		int k = 3;

		List<Integer> firstNegNums = FirstNegativeIntegerInEveryWindowOfSizeKFixedWindowQueue
				.firstNegativeInWindow(nums, k);
		firstNegNums.forEach((n) -> System.out.println(n));

	}

}
