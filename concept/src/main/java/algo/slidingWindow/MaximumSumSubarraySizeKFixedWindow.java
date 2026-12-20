package algo.slidingWindow;

import java.util.ArrayList;
import java.util.List;

/*Problem 1: Maximum Sum Subarray of Size K (Fixed Window)
Problem Statement:
You are analyzing server response-time spikes across consecutive seconds. 
Given an integer array nums and an integer k, find the maximum sum of any contiguous subarray of length k

Constraints:
1<=k<=nums.length<=10 power 5;
-10 power 4<=num[i]<10 power 4
Expected: O(n) time O(1) space

Sample Input / Output:
Input:  nums = [2, 1, 5, 1, 3, 2], k = 3
Output: 9
Explanation: Subarray [5, 1, 3] has the maximum sum of 9.
*
*/

public class MaximumSumSubarraySizeKFixedWindow {
	// Approach:brute-force nested loop approach
	public static int getMaxSumSubarraySizeK(int arr[], int k) {

		int n = arr.length;
		int maxSum = 0;
		int currSum = 0;
		List<Integer> sumKSize = new ArrayList<>();
		for (int i = 0; i <= n - k; i++) {
			for (int j = i; j < i + k; j++) {
				currSum += arr[j];
			}
			sumKSize.add(currSum);
			currSum = 0;
		}

		for (int s : sumKSize) {
			if (s > maxSum) {
				maxSum = s;
			}
		}

		return maxSum;
	}

	// Approach:Sliding window
	public static int getMaxSumSubarraySizeKViaSW(int arr[], int k) {
		if (arr == null || arr.length < k || k <= 0) {
			throw new IllegalArgumentException("Invalid Input");
		}
		// 1. Sum the first window of size k
		int winSum = 0;
		for (int i = 0; i < k; i++) {
			winSum += arr[i];
		}
		int maxSum = winSum;

		// 2. Slide the window: add incoming right element, subtract outgoing left
		// element
		for (int i = k; i < arr.length; i++) {
			winSum += arr[i] - arr[i - k];
			maxSum = Math.max(maxSum, winSum);
		}
		return maxSum;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums = { 2, 1, 5, 1, 3, 2 };
		int k = 3;
		System.out.println(MaximumSumSubarraySizeKFixedWindow.getMaxSumSubarraySizeKViaSW(nums, k));

	}

}
