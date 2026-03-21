package com.javaInnovations.algorithm.lecture_algorithm_2.solution;

import java.util.Arrays;

public class Example03InsertionSortStep2 {
  public static void main(String[] args) {
    int[] data = {9, 3, 6, 1, 2};
    // {9, 3, 6, 1, 2}  {9, 8, 7, 2, 3, 4}

    for (int pass = 1; pass < data.length; pass++) {
      int key = data[pass];
      int j = pass - 1;
      while (j >= 0 && data[j] > key) {
        data[j + 1] = data[j];
        j--;
      }
      data[j + 1] = key;
      System.out.println(Arrays.toString(data));
    }
  }
}
