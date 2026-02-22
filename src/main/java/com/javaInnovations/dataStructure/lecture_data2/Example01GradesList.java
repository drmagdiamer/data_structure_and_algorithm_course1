package com.javaInnovations.dataStructure.lecture_data2;

import static com.javaInnovations.util.StudentUtil.getLetterGrade;

import java.util.ArrayList;
import java.util.Scanner;

public class Example01GradesList {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // 1. Create ArrayList
    ArrayList<Integer> grades = new ArrayList<>();
    int i = 1;
    // 2. Fill list using classic loop
    while (true) {
      System.out.print("Enter grade #" + i + ": ");
      i++;
      int grade = input.nextInt();
      if (grade < 0) {
        break;
      }
      grades.add(grade);
    }
    // 3. Compute sum using enhanced for-loop
    int sum = 0;
    for (Integer x : grades) {
      sum += x;
    }
    // 4. Compute average
    double average = (double) sum / grades.size();

    int sum2 = 0;
    for (int j = 0; j < grades.size(); j++) {
      sum2 += grades.get(j);
    }
    double average2 = (double) sum2 / grades.size();

    // 5. Letter grade
    String letter = getLetterGrade(average);
    // 6. Print output
    System.out.println("Average = " + average);
    System.out.println("Letter Grade = " + letter);

    letter = getLetterGrade(average2);
    // 6. Print output
    System.out.println("Average = " + average2);
    System.out.println("Letter Grade = " + letter);
  }
}
