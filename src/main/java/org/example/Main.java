package org.example;
import java.io.FileReader;
import java.util.ArrayList;
import org.example.ListReader;


public class Main {

    public static void main(String[] args) {

        ArrayList<StudentsList> students =
                ListReader.loadStudents("Students.txt");

        System.out.println("Students with grade 5:");
        students.stream()
                .filter(s -> s.getScore() == 5)
                .forEach(System.out::println);

        double average = students.stream()
                .mapToInt(StudentsList::getScore)
                .average()
                .orElse(0);

        System.out.println("\nAverage grade: " + average);

        long countOfFives = students.stream()
                .filter(s -> s.getScore() == 5)
                .count();

        System.out.println("Number of students with grade 5: " + countOfFives);
    }
}
