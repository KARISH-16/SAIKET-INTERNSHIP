package Internship;
import java.io.*;
import java.util.Scanner;
public class SimpleTextAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter file name: ");
        String fileName = sc.nextLine();

        int lines = 0;
        int words = 0;
        int characters = 0;

        try {
            File file = new File(fileName);
            Scanner fileReader = new Scanner(file);

            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();
                lines++;
                characters += line.length();

                String[] wordArray = line.split(" ");
                words += wordArray.length;
            }

            fileReader.close();

            System.out.println("\n--- FILE ANALYSIS ---");
            System.out.println("Lines: " + lines);
            System.out.println("Words: " + words);
            System.out.println("Characters: " + characters);

        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
        }

        sc.close();
    }
}
