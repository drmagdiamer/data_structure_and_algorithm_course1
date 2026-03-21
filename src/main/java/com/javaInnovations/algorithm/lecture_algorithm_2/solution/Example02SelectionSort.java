package com.javaInnovations.algorithm.lecture_algorithm_2.solution;

import java.util.Arrays;

public class Example02SelectionSort {
  public static void main(String[] args) {
    int[] data = {3, 9, 6, 1, 2};

    int minPosition = 0;
    for (int i = 0; i < data.length - 1; i++) {
      minPosition = i;
      System.out.println(" i = " + i);
      for (int j = i + 1; j < data.length; j++) {
        System.out.print(".");
        if (data[j] < data[minPosition]) {
          minPosition = j;
        }
      }
      System.out.println();
      if (minPosition != i) {
        System.out.println(" swapping " + data[i] + " with " + data[minPosition]);
        int temp = data[i];
        data[i] = data[minPosition];
        data[minPosition] = temp;
      }
      System.out.println(Arrays.toString(data));
      System.out.println();
    }
  }
}
