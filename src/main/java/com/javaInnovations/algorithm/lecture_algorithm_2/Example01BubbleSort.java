package com.javaInnovations.algorithm.lecture_algorithm_2;

import java.util.Arrays;

public class Example01BubbleSort {
  public static void main(String[] args) {
    int[] data = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 12, 11};

    for (int pass = 0; pass < data.length - 1; pass++) {
      boolean swapped = false;
      for (int i = 0; i < data.length - pass - 1; i++) {
        System.out.print(".");
        if (data[i] > data[i + 1]) {
          int temp = data[i];
          data[i] = data[i + 1];
          data[i + 1] = temp;
          swapped = true;
        }
      }
      System.out.println();
      if (swapped == false) break;
      System.out.println(Arrays.toString(data));
    }
  }
}
