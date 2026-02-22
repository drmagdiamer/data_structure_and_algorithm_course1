package com.javaInnovations.dataStructure.lecture_data2;

import com.javaInnovations.model.Student;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Example02StudentList {
  public static void main(String[] args) {
    Student student1 = new Student("John", 20, 86F);
    Student student2 = new Student("Alice", 22, 93F);
    Student student3 = new Student("Bob", 19, 84F);
    Student student4 = new Student("Alice", 22, 93F);

    List<Student> students = new ArrayList<>();

    students.add(student1);
    students.add(student2);
    students.add(student3);
    students.add(student4);

    System.out.println("Number of students in the set: " + students.size());
    System.out.println("Students : " + students);

    Student[] array = new Student[students.size()];
    array[0] = student1;
    array[1] = student2;
    array[2] = student3;
    array[3] = student4;

    System.out.println("Number of students in the set: " + array.length);
    System.out.println("Students : " + Arrays.toString(array));
  }
}
