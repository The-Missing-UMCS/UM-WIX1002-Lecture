package edu.wix1002.impl;

import java.util.Arrays;

public class Exercise05Impl {

    private Exercise05Impl() {
    }

    public static int[] bubbleSortAscending(int[] array) {
        int[] result = Arrays.copyOf(array, array.length);
        // TODO: Implement bubble sort to sort the result array ascendingly
        return result;
    }

    public static int[] bubbleSortDescending(int[] array) {
        int[] result = Arrays.copyOf(array, array.length);
        // TODO: Implement bubble sort to sort the result array descendingly
        return result;
    }

    public static int linearSearch(int[] array, int target) {
        // TODO: Implement linear search here
        return -1;
    }

    public static int binarySearchAscending(int[] array, int target) {
        // TODO: Implement binary search here. Note that the given array can be unsorted.
        return -1;
    }

}
