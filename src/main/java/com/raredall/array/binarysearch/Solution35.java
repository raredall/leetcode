package com.raredall.array.binarysearch;

import java.util.Arrays;

/**
 * 35. 搜索插入位置
 *
 * @author Raredall
 */
public class Solution35 {

    public int searchInsert(int[] nums, int target) {
        int i = Arrays.binarySearch(nums, target);
        return i >= 0 ? i : -i - 1;
    }

}
