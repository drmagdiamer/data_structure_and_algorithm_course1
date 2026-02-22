package com.javaInnovations.algorithm.lecture_algorithm_1;

import com.javaInnovations.util.InputUtil;

public class Example06CreatingAReverseTriangle {
  public static void main(String[] args) {
    int length = InputUtil.readInteger("Please enter the length of the triangle");

    for (int i = 0; i < length; i++) {
      for (int j = 0; j < length; j++) {
        if (i + j >= length) break;
        System.out.print("*");
      }
      System.out.println();
    }
    System.out.println("\n\n\n");
    for (int i = 0; i < length; i++) {
      for (int j = 0; i + j < length; j++) {
        System.out.print("*");
      }
      System.out.println();
    }
  }
}
