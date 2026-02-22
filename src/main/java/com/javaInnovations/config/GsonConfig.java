package com.javaInnovations.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class GsonConfig {
  public static Gson GSON = new GsonBuilder().setPrettyPrinting().create();
}
