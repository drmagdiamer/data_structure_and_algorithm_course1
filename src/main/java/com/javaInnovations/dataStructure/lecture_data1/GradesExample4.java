package com.javaInnovations.dataStructure.lecture_data1;

import static com.javaInnovations.util.StudentUtil.getLetterGrade;

import java.util.Scanner;

public class GradesExample4 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // 1. Ask user for number of grades
    System.out.print("How many grades do you want to enter? ");
    int n = input.nextInt();
    // 2. Create the array
    int[] grades = new int[n];
    // 3. Fill the array (using the classic loop for input)
    for (int i = 0; i < grades.length; i++) {
      System.out.print("Enter grade #" + (i + 1) + ": ");
      grades[i] = input.nextInt();
    }
    // 4. Compute the sum using enhanced loop
    int sum = 0;
    for (int x : grades) {
      sum += x;
    }
    // 5. Compute average
    double average = (double) sum / grades.length;
    // 6. Letter grade
    String letter = getLetterGrade(average);
    // 7. Print results
    System.out.println("Average = " + average);
    System.out.println("Letter Grade = " + letter);
  }
}
