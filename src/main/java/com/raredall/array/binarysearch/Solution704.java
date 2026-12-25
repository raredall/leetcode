package com.raredall.array.binarysearch;

import java.util.Arrays;

/**
 * 704. 二分查找
 *
 * @author Raredall
 */
public class Solution704 {

    public int search(int[] nums, int target) {
        int i = Arrays.binarySearch(nums, target);
        return i >= 0 ? i : -1;
    }

}
