package com.javaInnovations.model;

import com.javaInnovations.config.GsonConfig;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Person {
  private Integer id;
  private String name;
  private int age;

  @Override
  public String toString() {
    return GsonConfig.GSON.toJson(this);
  }
}
