package org.example;

import org.example.StudentsList;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class ListReader {

    public static ArrayList<StudentsList> loadStudents(String fileName) {
        ArrayList<StudentsList> students = new ArrayList<>();

        try (Scanner scanner = new Scanner(new File(fileName))) {

            while (scanner.hasNext()) {
                String name = scanner.next();
                String surname = scanner.next();
                int score = scanner.nextInt();

                students.add(new StudentsList(name, surname, score));
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
        }

        return students;
    }
}

