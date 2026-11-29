package com.bazel.crashlytics;

import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

/**
 * A simple executable to echo content into a file.
 *
 * Instead of using `echo` in a genrule, we can use this wrapper to simplify
 * multiplatform support. Windows and Linux has different syntax for `echo`
 * calls.
 */
public class Crashlytics {

  public static void main(String[] args) throws Exception {
    String propertiesFileContent = args[0];
    String outFile = args[1];

    if (args.length == 3) {
      List<String> lines = Files.readAllLines(Paths.get(args[2]));
      if (lines.size() != 1 || !lines.get(0).matches("[0-9a-fA-F]{32}")) {
        throw new IllegalArgumentException(
            "Expected a single Crashlytics build ID (32 hexadecimal digits) in " + args[2]);
      }
      propertiesFileContent = propertiesFileContent.replace("{build_id}", lines.get(0));
    }
    try (BufferedWriter w = Files.newBufferedWriter(Paths.get(outFile))) {
      w.write(propertiesFileContent);
    }

  }

}
