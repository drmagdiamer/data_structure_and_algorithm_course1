package com.javaInnovations.algorithm.lecture_algorithm_2;

import java.util.Arrays;

public class Example01BubbleSort {
  public static void main(String[] args) {
    int[] data = {13, 12, 11, 7, 5, 1};
    //        {5, 13, 7 , 1, 12, 11};
    for (int pass = 0; pass < data.length - 1; pass++) {
      for (int i = 0; i < data.length - 1; i++) {
        if (data[i] > data[i + 1]) {
          int temp = data[i];
          data[i] = data[i + 1];
          data[i + 1] = temp;
        }
      }
      System.out.println(Arrays.toString(data));
    }
  }
}
