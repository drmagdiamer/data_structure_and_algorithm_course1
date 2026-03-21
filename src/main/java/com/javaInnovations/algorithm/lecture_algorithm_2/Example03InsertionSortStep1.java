package com.javaInnovations.algorithm.lecture_algorithm_2;

import java.util.Arrays;

public class Example03InsertionSortStep1 {
  public static void main(String[] args) {
    int[] data = {9, 3, 6, 1, 2};
    System.out.println(Arrays.toString(data));
    for (int pass = 1; pass < data.length; pass++) {
      int target = data[pass];
      int startPosition = 0;
      for (int i = 0; i < pass; i++) {
        if (data[i] < target) {
          continue;
        } else {
          startPosition = i;
          break;
        }
      }
      for (int j = pass; j > startPosition; j--) {
        swap(data, j, j - 1);
      }
      System.out.println(Arrays.toString(data));
    }
  }

  static void swap(int[] x, int a, int b) {
    System.out.print(".");
    int t = x[a];
    x[a] = x[b];
    x[b] = t;
  }
}
