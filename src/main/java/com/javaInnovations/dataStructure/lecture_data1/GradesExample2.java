package com.javaInnovations.dataStructure.lecture_data1;

import static com.javaInnovations.util.StudentUtil.getLetterGrade;

public class GradesExample2 {
  public static void main(String[] args) {

    // 1. Create a 1D array of grades
    int[] grades = {90, 85, 78, 92, 88};

    // 2. Compute the sum using enhanced for-loop
    int sum = 0;
    for (int x : grades) {
      sum += x;
    }

    boolean[] test = {true, false, true};
    for (boolean b : test) {
      System.out.println(b);
    }

    // 3. Calculate the average
    double average = (double) sum / grades.length;

    // 4. Determine the letter grade
    String letter = getLetterGrade(average);

    // 5. Print results
    System.out.println("Average = " + average);
    System.out.println("Letter Grade = " + letter);
  }
}
