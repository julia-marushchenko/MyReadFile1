/**
 *  Java program to read and print text from file line by line.
 */

package com.myread;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) throws IOException {

        // Read and print data from file.
        Files.lines(Paths.get("file.txt")).forEach(System.out::println);

    }
}