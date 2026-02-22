package com.javaInnovations.model;

import java.util.Objects;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Student extends Object {
  private String name;
  private Integer id;
  private Float grade;

  @Override
  public String toString() {
    return "Student{" + "name='" + name + '\'' + ", id=" + id + ", grade=" + grade + '}';
  }

  @Override
  public boolean equals(Object other) {
    if (!(other instanceof Student student)) return false;
    return Objects.equals(name, student.name)
        && Objects.equals(id, student.id)
        && Objects.equals(grade, student.grade);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, id, grade);
  }
}
