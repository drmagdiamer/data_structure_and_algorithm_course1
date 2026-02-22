package com.javaInnovations.algorithm.lecture_algorithm_1.solution;

import com.javaInnovations.util.InputUtil;

public class Example08CreatingAReverseDisplacedTriangle {
  public static void main(String[] args) {
    int length = InputUtil.readInteger("Please enter the length of the triangle");
    for (int i = 0; i < length; i++) {
      for (int j = 0; j < i; j++) {
        System.out.print(".");
      }
      for (int j = 0; (i + j) < length; j++) {
        System.out.print("*");
      }
      System.out.println();
    }
  }
}
