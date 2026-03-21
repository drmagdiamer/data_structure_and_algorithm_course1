package com.javaInnovations.algorithm.lecture_algorithm_2.solution;

import static com.javaInnovations.util.InputUtil.readInteger;

public class Example04FactorialRecursive {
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
    if (n == 0) return 1;
    if (n < 0) {
      throw new RuntimeException("Illegal argument for Factorial");
    }
    int tmp = factorial(n - 1);
    return n * tmp;
  }
}
