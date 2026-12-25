package com.raredall.array.binarysearch;

/**
 * 34. 在排序数组中查找元素的第一个和最后一个位置
 *
 * @author Raredall
 */
public class Solution34 {

    public int[] searchRange(int[] nums, int target) {
        int left = binarySearch(nums, 0, nums.length, target, true);
        if (left < 0) {
            return new int[] { -1, -1 };
        }
        int right = binarySearch(nums, left, nums.length, target, false);
        return new int[] { left, right };
    }

    private int binarySearch(int[] a, int fromIndex, int toIndex, int target, boolean lower) {
        int low = fromIndex;
        int high = toIndex - 1;
        int resultIndex = -1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            int midVal = a[mid];
            if (midVal < target) {
                low = mid + 1;
            }
            else if (midVal > target) {
                high = mid - 1;
            }
            else {
                resultIndex = mid;
                if (lower) {
                    high = mid - 1;
                }
                else {
                    low = mid + 1;
                }
            }
        }
        return resultIndex;
    }

}
