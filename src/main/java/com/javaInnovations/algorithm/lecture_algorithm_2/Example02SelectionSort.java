package com.javaInnovations.algorithm.lecture_algorithm_2;

import java.util.Arrays;

public class Example02SelectionSort {
  public static void main(String[] args) {
    int[] data = {3, 9, 6, 1, 2};

    for (int targetPosition = 0; targetPosition < data.length - 1; targetPosition++) {
      int minPosition = targetPosition;

      for (int currentPosition = targetPosition + 1;
          currentPosition < data.length;
          currentPosition++) {
        if (data[minPosition] > data[currentPosition]) {
          minPosition = currentPosition;
        }
      }
      if (targetPosition != minPosition) {
        int temp = data[targetPosition];
        data[targetPosition] = data[minPosition];
        data[minPosition] = temp;
      }
      System.out.println(Arrays.toString(data));
    }
  }
}
