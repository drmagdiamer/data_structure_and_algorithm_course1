package com.javaInnovations.algorithm.lecture_algorithm_2.solution;

import static com.javaInnovations.util.InputUtil.readInteger;

public class Example04FactorialLoop {
  public static void main(String[] args) {
    int n = readInteger("Please enter a number ");

    try {
      int result = factorial(n);
      System.out.println("Factorial of " + n + " is " + result);
    } catch (Exception e) {
      System.out.println(e.getMessage());
    }
  }

  private static int factorial(int n) {
    int result = 1;
    if (n == 0) return 1;
    if (n < 0) {
      throw new RuntimeException("Illegal argument for Factorial");
    }
    for (int i = 1; i <= n; i++) {
      result *= i;
    }
    return result;
  }
}
