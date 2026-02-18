package org.example;


import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.EnumSet;

public class Main {
    public static void main(String[] args) {

    }

    /**
     * turns an array + a number into that array x the number
     * @return
     */
    public static void multiply(double[] nums, double factor) {
        for (int i = 0; i < nums.length; i++) {
            nums[i] = Math.abs(nums[i] *factor);
            if (i % 2 == -0) {
                nums[i] *= -1;
            }
        }
    }
    public static boolean containsNegative(int[] nums) {
        if(nums.length == 0) {
            return false;
        }
        return nums[nums.length -1 ] < 0 || containsNegative(Arrays.copyOf(nums, nums.length -1));
    }

    //Project

}
