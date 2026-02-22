package com.javaInnovations.algorithm.lecture_algorithm_1;

import com.javaInnovations.util.InputUtil;

public class Example07 {
  public static void main(String[] args) {
    int length = InputUtil.readInteger("Please enter the length of the triangle");
    for (int i = 0; i < length; i++) {
      for (int j = 0; j < length; j++) {
        if (i + j < length - 1) System.out.print(".");
        else System.out.print("*");
      }
      System.out.println();
    }
    System.out.println("\n\n\n");
    for (int i = 0; i < length; i++) {
      for (int j = 0; i + j < length - 1; j++) {
        System.out.print(".");
      }
      for (int k = 0; k <= i; k++) {
        System.out.print("*");
      }
      System.out.println();
    }
  }
}
