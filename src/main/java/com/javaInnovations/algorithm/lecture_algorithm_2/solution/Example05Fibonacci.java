package com.javaInnovations.algorithm.lecture_algorithm_2.solution;

import static com.javaInnovations.util.InputUtil.readInteger;

public class Example05Fibonacci {
  public static void main(String[] args) {
    int n = readInteger("Please enter a number ");
    try {
      int result = fibonacci(n);
      System.out.println("Fibonacci of " + n + " is " + result);
    } catch (Exception e) {
      System.out.println(e.getMessage());
    }
  }

  private static int fibonacci(int n) {
    if (n == 0) {
      return 0;
    }
    if (n == 1) {
      return 1;
    }
    if (n < 0) {
      throw new RuntimeException("Illegal argument for fibonacci");
    }
    return fibonacci(n - 1) + fibonacci(n - 2);
  }
}
