package com.javaInnovations.algorithm.lecture_algorithm_1;

import java.util.Scanner;

public class Example02ReadingInputInteger {
  public static void main(String[] args) {
    int size = readInteger("Please enter the size of the square");
    System.out.println(" size is " + size);
  }

  public static int readInteger(String message) {
    int response = 0;
    Scanner input = new Scanner(System.in);
    System.out.print(message + " : ");
    while (true) {
      try {
        response = input.nextInt();
        break;
      } catch (Exception e) {
        System.out.println("\nPlease enter a valid integer value");
        System.out.print(message + " : ");
        input.nextLine(); // consume the invalid token / rest of line to avoid infinite loop
      }
    }
    return response;
  }
}
