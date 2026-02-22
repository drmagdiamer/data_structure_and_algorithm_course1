package com.javaInnovations.algorithm.lecture_algorithm_1.solution;

import com.javaInnovations.util.InputUtil;

public class Example03CreatingTheSquare {
  public static void main(String[] args) {
    int size = InputUtil.readInteger("Please enter the size of the square");
    for (int i = 0; i < size; i++) {
      for (int j = 0; j < size; j++) {
        System.out.print("*");
      }
      System.out.println();
    }
  }
}
