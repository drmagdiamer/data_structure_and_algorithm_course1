package com.javaInnovations.dataStructure.lecture_data2;

import com.javaInnovations.model.Student;

import java.util.HashSet;
import java.util.Set;

public class Example04StudentSet {
  public static void main(String[] args) {
    Student student1 = new Student("John", 20, 86F);
    Student student2 = new Student("Alice", 22, 93F);
    Student student3 = new Student("Bob", 19, 84F);
    Student student4 = new Student("Alice", 22, 93F);

    Set<Student> students = new HashSet<Student>();

    students.add(student1);
    students.add(student2);
    students.add(student3);
    students.add(student4);

    System.out.println("Number of students in the set: " + students.size());
    System.out.println("Hash code: " + students);
  }
}
