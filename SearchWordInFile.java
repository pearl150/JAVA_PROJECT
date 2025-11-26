package com.ncu;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class SearchWordInFile {
    public static void main(String[] args) {
        String fileName = "sample.txt";   // File to read
        String wordToFind = "hello";      // Word to search

        int count = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] words = line.split("\\W+"); // split by non-word characters

                for (String word : words) {
                    if (word.equalsIgnoreCase(wordToFind)) {
                        count++;
                    }
                }
            }

            if (count > 0) {
                System.out.println("Word '" + wordToFind + "' found " + count + " times.");
            } else {
                System.out.println("Word '" + wordToFind + "' not found in the file.");
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
