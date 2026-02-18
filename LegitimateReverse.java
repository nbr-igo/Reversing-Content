// Saving User content, concurrently reversing content
import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;


public class LegitimateReverse{
    public static void main(String[] args){ // Start 
    Scanner scanner = new Scanner(System.in);
        ArrayList<String> contents = new ArrayList<String>(); // Initilizing Array Storing User Input
        ArrayList<String> reversedContents = new ArrayList<String>(); // Initilizing Array where reverse content will be stored

        System.out.println("Enter contents:"); // Start of asking user to input 
        while(true){
            String content = scanner.nextLine();
            if (content.isEmpty()){ // If user does not provide input BREAK
                break;
            }
            contents.add(content); // Adding User Input into ArrayList contents 
        }
        contentsOnToFile1(contents); // Saving User Input onto a file1.txt
        contentsInFile1ReveredOnFile2(contents, reversedContents); // Saving reverse content to file2.txt
        scanner.close();
    }

    static void contentsOnToFile1(ArrayList<String> contents){ // Method: Saves user input
        try (FileWriter writer = new FileWriter("file1.txt")){ // If file1.txt exist append if not create file1.txt
            System.out.println("The contents you provided can be found in file1.txt");
            for (String content : contents) { // Writing out ArrayList contents on to file1.txt
                writer.write(content + System.lineSeparator()); // Format on file1.txt
            }      
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    static void contentsInFile1ReveredOnFile2(ArrayList<String> contents,ArrayList<String> reversedContents){ // Method: Reverses User Input
        for (String content : contents) { // Looping through contenet in ArrayList<String> contents
            StringBuilder sb = new StringBuilder(content); // StringBuilder is initilized with the content on hand and stored in sb
            String reversedContent = sb.reverse().toString(); // Using an in built function of StringBuilder on sb to reverser the content in it, stored in reversedContent
            reversedContents.add(reversedContent); // Adding the reversedContent into ArrayList reversedContents
        }
        try (FileWriter writer = new FileWriter("file2.txt")){ // If file1.txt exist append if not create file1.txt
            System.out.println("The reversed contents can be found in file2.txt");
            for (String reversedcontent : reversedContents) { // Printing/Storing reversed content onto file2.txt
                writer.write(reversedcontent + System.lineSeparator()); // Format on file2.txt
            }      
        } catch (IOException e) {
                System.out.println(e.getMessage());
            }
    }
}