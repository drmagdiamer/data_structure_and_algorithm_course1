package com.javaInnovations.dataStructure.lecture_data1;

public class ArrayIntroExample1 {
  public static void main(String[] args) {
    int[] numbers = null;
    try {
      numbers[0] = 10;
    } catch (Exception e) {
      System.out.println(
          "Exception occurred while trying to assign value to the array : " + e.getMessage());
      System.out.println(e.getClass().getName());
      // java.lang.NullPointerException
    }
    numbers = new int[5];
    for (int i = 0; i < numbers.length; i++) {
      System.out.println("numbers [" + i + "] " + numbers[i]);
    }

    try {
      System.out.println(numbers[5]);
    } catch (Exception e) {
      System.out.println(
          "Exception occurred while trying to read a value from an array : " + e.getMessage());
      System.out.println(e.getClass().getName());
      // java.lang.ArrayIndexOutOfBoundsException
    }
  }
}
