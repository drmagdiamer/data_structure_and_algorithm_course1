package com.javaInnovations.algorithm.lecture_algorithm_1.solution;

import com.javaInnovations.util.InputUtil;

public class Example04CreatingARectangle {
  public static void main(String[] args) {
    int length = InputUtil.readInteger("Please enter the length of the rectangle");
    int width = InputUtil.readInteger("Please enter the width of the rectangle");
    for (int i = 0; i < width; i++) {
      for (int j = 0; j < length; j++) {
        System.out.print("*");
      }
      System.out.println();
    }
  }
}
