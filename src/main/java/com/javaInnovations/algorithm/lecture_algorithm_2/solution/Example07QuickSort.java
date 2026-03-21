package com.javaInnovations.algorithm.lecture_algorithm_2.solution;

import static com.javaInnovations.util.ArraysUtil.getArrayRangeString;

import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

public class Example07QuickSort {

  public static void quickSort(int[] arr) {
    if (arr == null || arr.length <= 1) return;
    quickSort(arr, 0, arr.length - 1);
  }

  private static void quickSort(int[] arr, int lo, int hi) {
    System.out.println("Calling quickSort for array" + getArrayRangeString(arr, lo, hi));
    if (lo >= hi) return;

    // Optional but recommended: randomize pivot to avoid worst-case patterns
    int pivotIndex = ThreadLocalRandom.current().nextInt(lo, hi + 1);
    swap(arr, pivotIndex, hi);

    int p = partition(arr, lo, hi); // p is pivot's final index
    System.out.println("After partition method for array" + getArrayRangeString(arr, lo, hi));
    quickSort(arr, lo, p - 1);
    quickSort(arr, p + 1, hi);
  }

  private static int partition(int[] arr, int from, int to) {
    System.out.println("\n\n");
    System.out.println("Getting partition for array" + getArrayRangeString(arr, from, to));

    int pivot = arr[to];
    int i = from - 1; // boundary of <= pivot
    System.out.println("Pivot is " + pivot + " and starting i = " + i);
    for (int j = from; j < to; j++) {
      if (arr[j] <= pivot) {
        i++;
        swap(arr, i, j);
        System.out.println(
            "j = "
                + j
                + " Setting i = "
                + (i)
                + " and swapping "
                + arr[i]
                + " and "
                + arr[j]
                + " RESULTING IN "
                + getArrayRangeString(arr, from, to));
      } else {
        System.out.println(
            "j = " + j + " Not swapping " + arr[j] + " because it's > pivot " + pivot);
      }
    }
    // place pivot right after the <= region
    swap(arr, i + 1, to);
    System.out.println(
        "After placing pivot in final position, setting i = "
            + (i + 1)
            + " and swapping "
            + arr[i + 1]
            + " and "
            + arr[to]
            + " RESULTING IN "
            + getArrayRangeString(arr, from, to));
    return i + 1;
  }

  private static void swap(int[] arr, int a, int b) {
    if (a == b) return;
    int tmp = arr[a];
    arr[a] = arr[b];
    arr[b] = tmp;
  }

  // Demo
  public static void main(String[] args) {
    int[] arr = {5, 4, 3, 2, 1} ;

    // {19, 7, 15, 12, 16, 18, 4, 11, 13}
      //{5, 4, 3, 2, 1}
    quickSort(arr);
    System.out.println(Arrays.toString(arr));
  }
}
