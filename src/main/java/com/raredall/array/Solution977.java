package com.raredall.array;

/**
 * 977. 有序数组的平方
 *
 * @author Raredall
 */
public class Solution977 {

    public int[] sortedSquares(int[] nums) {
        int length = nums.length;
        int left = 0;
        int right = length - 1;
        int[] result = new int[length];

        for (int i = length - 1; i >= 0; --i) {
            if (Math.abs(nums[left]) > nums[right]) {
                result[i] = nums[left] * nums[left];
                ++left;
            }
            else {
                result[i] = nums[right] * nums[right];
                --right;
            }
        }

        return result;
    }

}
