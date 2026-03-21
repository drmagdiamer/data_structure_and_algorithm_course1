package com.javaInnovations.util;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ArraysUtil {
  /**
   * Returns a String representation of the array from index x to y (inclusive) using Streams to
   * avoid creating an intermediate array in memory.
   */
  public static String getArrayRangeString(int[] arr, int x, int y) {
    // Validation to ensure indices are within the array bounds
    if (arr == null || x < 0 || y >= arr.length || x > y) {
      return "[]";
    }

    // Arrays.stream(array, start, end) uses an exclusive end index, so we use y + 1
    return Arrays.stream(arr, x, y + 1)
        .mapToObj(String::valueOf)
        .collect(Collectors.joining(", ", "[", "]"));
  }

  public static void main(String[] args) {
    int[] numbers = {1, 4, 6, 8, 10, 12};
    System.out.println(getArrayRangeString(numbers, 0, 2));
    // Output: [1, 4, 6]
  }
}
