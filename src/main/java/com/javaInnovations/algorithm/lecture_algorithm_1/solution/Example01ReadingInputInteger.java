package com.javaInnovations.algorithm.lecture_algorithm_1.solution;

import java.util.Scanner;

public class Example01ReadingInputInteger {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // ask the user to enter the size of the square
    System.out.print("Please enter the size of the square : ");
    int size = 0;
    while (true) {
      try {
        size = input.nextInt();
        break;
      } catch (Exception e) {
        System.out.print("\n Please enter a valid integer value : ");
        input.nextLine(); // consume the invalid token / rest of line to avoid infinite loop
      }
    }
    System.out.println(" size is " + size);
  }
}
