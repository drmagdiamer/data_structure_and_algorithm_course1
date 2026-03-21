package com.javaInnovations.algorithm.lecture_algorithm_2.solution;

import static com.javaInnovations.util.ArraysUtil.getArrayRangeString;

import java.util.Arrays;

public class Example06MergeSortOptimized {
  public static void mergeSort(int[] arr) {
    if (arr == null || arr.length <= 1) return;
    int[] temp = new int[arr.length];
    mergeSort(arr, temp, 0, arr.length - 1);
  }

  private static void mergeSort(int[] arr, int[] temp, int left, int right) {
    System.out.println("mergeSort called with left = " + left + ", right = " + right);
    if (left >= right) return; // 0 or 1 element

    int mid = left + (right - left) / 2;

    System.out.println(
        "Dividing array into "
            + getArrayRangeString(arr, left, mid)
            + " and "
            + getArrayRangeString(arr, mid + 1, right));

    mergeSort(arr, temp, left, mid);
    mergeSort(arr, temp, mid + 1, right);

    merge(arr, temp, left, mid, right);
  }

  private static void merge(int[] arr, int[] temp, int left, int mid, int right) {
    System.out.println(
        "Merging "
            + getArrayRangeString(arr, left, mid)
            + " and "
            + getArrayRangeString(arr, mid + 1, right));

    if (right - mid >= 3) {
      System.out.println("TEST");
    }
    // Copy the relevant slice into temp
    for (int i = left; i <= right; i++) {
      temp[i] = arr[i];
    }

    int i = left; // pointer for left half
    int j = mid + 1; // pointer for right half
    int k = left; // write pointer back into arr

    while (i <= mid && j <= right) {
      //            System.out.println("Comparing " + temp[i] + " and " + temp[j]);
      // <= makes it STABLE (keeps original order for equals)
      if (temp[i] <= temp[j]) {
        arr[k++] = temp[i++];
      } else {
        arr[k++] = temp[j++];
      }
    }

    // Copy any leftovers from left half (right half leftovers are already in place)
    while (i <= mid) {
      arr[k++] = temp[i++];
    }
    // NOT NEEDED
    //        while (j <= mid) {
    //            arr[k++] = temp[j++];
    //        }
  }

  // Demo
  public static void main(String[] args) {
    int[] arr = {38, 27, 43, 3, 9, 82, 10};
    mergeSort(arr);
    System.out.println(Arrays.toString(arr));
  }
}
