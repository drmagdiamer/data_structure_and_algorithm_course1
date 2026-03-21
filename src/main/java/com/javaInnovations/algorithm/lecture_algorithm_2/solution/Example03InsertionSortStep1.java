package com.javaInnovations.algorithm.lecture_algorithm_2.solution;

import java.util.Arrays;

public class Example03InsertionSortStep1 {
  public static void main(String[] args) {
    int[] data = {9, 8, 7, 2, 3, 4};
    // {9, 3, 6, 1, 2}

    for (int pass = 1; pass < data.length; pass++) {
      int key = data[pass];
      int start = 0;
      for (int j = 0; j < pass; j++) {
        if (key > data[j]) {
          continue;
        } else {
          start = j;
          break;
        }
      }
      System.out.println("pass = " + pass + ", key = " + key + ", start = " + start);
      for (int j = pass; j > start; j--) {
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

/*
int i = pass -1;
            while(i >= 0 && data[i] > key){
                data[i+1] = data[i];
                i--;
            }
            data[i+1] = key;
 */
