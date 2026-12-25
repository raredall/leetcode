package com.raredall.array.binarysearch;

/**
 * 367. 有效的完全平方数
 *
 * @author Raredall
 */
public class Solution367 {

    public boolean isPerfectSquare(int num) {
        int left = 0;
        int right = num / 2 + 1;

        while (left <= right) {
            int mid = (left + right) >>> 1;
            long midSquare = (long) mid * mid;
            if (midSquare < num) {
                left = mid + 1;
            }
            else if (midSquare > num) {
                right = mid - 1;
            }
            else {
                return true;
            }
        }

        return false;
    }

}
