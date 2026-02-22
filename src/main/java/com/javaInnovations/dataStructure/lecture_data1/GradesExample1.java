package com.javaInnovations.dataStructure.lecture_data1;

import static com.javaInnovations.util.StudentUtil.getLetterGrade;

import com.javaInnovations.util.StudentUtil;

public class GradesExample1 {
  public static void main(String[] args) {

    // 1. Create a 1D array of grades
    int[] grades = {90, 85, 78, 92, 88};
    String st = "Hello";

    // 2. Compute the sum using a classic for loop
    int sum = 0;
    for (int i = 0; i < grades.length; i++) {
      sum += grades[i];
      // sum = sum + grades[i];
    }

    // 3. Calculate the average
    double average = (double) sum / grades.length;

    int a = 5;
    int b = 2;
    int divide = a / b; // 2
    int reminder = a % b; // 1

    // 4. Determine the letter grade
    String letter = getLetterGrade(average);
    letter = StudentUtil.getLetterGrade(average);

    // 5. Print results
    System.out.println("Average = " + average);
    System.out.println("Letter Grade = " + letter);
  }
}
