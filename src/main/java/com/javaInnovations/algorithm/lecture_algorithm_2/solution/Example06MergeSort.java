package com.javaInnovations.algorithm.lecture_algorithm_2.solution;

import java.util.Arrays;

public class Example06MergeSort {
  public static int[] mergeSort(int[] arr) {
    System.out.println("mergeSort called for array " + Arrays.toString(arr));
    if (arr.length <= 1) return arr;

    int[] left = Arrays.copyOfRange(arr, 0, (int) Math.ceil(arr.length / 2.0));
    int[] right = Arrays.copyOfRange(arr, (int) Math.ceil(arr.length / 2.0), arr.length);

    left = mergeSort(left);
    right = mergeSort(right);

    return merge(left, right);
  }

  private static int[] merge(int[] left, int[] right) {
    System.out.println("merge " + Arrays.toString(left) + ", " + Arrays.toString(right));
    int leftPointer = 0;
    int rightPointer = 0;
    int[] result = new int[left.length + right.length];
    while (leftPointer < left.length || rightPointer < right.length) {
      if (leftPointer == left.length) {
        result[leftPointer + rightPointer] = right[rightPointer];
        rightPointer++;
        continue;
      }
      if (rightPointer == right.length) {
        result[leftPointer + rightPointer] = left[leftPointer];
        leftPointer++;
        continue;
      }
      int leftElement = left[leftPointer];
      int rightElement = right[rightPointer];
      if (leftElement < rightElement) {
        result[leftPointer + rightPointer] = leftElement;
        leftPointer++;
      } else {
        result[leftPointer + rightPointer] = rightElement;
        rightPointer++;
      }
    }

    return result;
  }

  public static void main(String[] args) {
    int[] arr = {38, 27, 43, 3, 9, 82, 10};
    arr = mergeSort(arr);
    System.out.println(Arrays.toString(arr));
  }
}
