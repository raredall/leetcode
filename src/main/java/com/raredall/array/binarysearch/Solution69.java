package com.raredall.array.binarysearch;

/**
 * 69. x 的平方根
 *
 * @author Raredall
 */
public class Solution69 {

    public int mySqrt(int x) {
        int left = 0;
        int right = x / 2 + 1;

        while (left <= right) {
            int mid = (left + right) >>> 1;
            long midSquare = (long) mid * mid;
            if (midSquare < x) {
                left = mid + 1;
            }
            else if (midSquare > x) {
                right = mid - 1;
            }
            else {
                return mid;
            }
        }

        return right;
    }

}
