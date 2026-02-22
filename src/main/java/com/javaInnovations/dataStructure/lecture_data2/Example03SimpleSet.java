package com.javaInnovations.dataStructure.lecture_data2;

import java.util.HashSet;
import java.util.Set;

public class Example03SimpleSet {
  public static void main(String[] args) {

    // Create a Set of integers
    Set<Integer> numbers = new HashSet<>();

    // Add values, including duplicates
    numbers.add(10);
    numbers.add(20);
    numbers.add(30);
    numbers.add(20); // duplicate
    numbers.add(10); // duplicate
    numbers.add(40);

    // Print the Set
    System.out.println("Values inside the set: " + numbers);

    // Display size
    System.out.println("Size of the set = " + numbers.size());
  }
}
