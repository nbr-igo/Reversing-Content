import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;


public class LegitimateReverse{
    public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
        ArrayList<String> contents = new ArrayList<String>();
        ArrayList<String> reversedContents = new ArrayList<String>();

        System.out.println("Enter contents:");
        while(true){
            String content = scanner.nextLine();
            if (content.isEmpty()){
                break;
            }
            contents.add(content);
        }
        contentsOnToFile1(contents);
        contentsInFile1ReveredOnFile2(contents, reversedContents);
        scanner.close();
    }

    static void contentsOnToFile1(ArrayList<String> contents){
        try (FileWriter writer = new FileWriter("file1.txt")){
            System.out.println("The contents you provided can be found in file1.txt");
            for (String content : contents) {
                writer.write(content + System.lineSeparator());
            }      
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    static void contentsInFile1ReveredOnFile2(ArrayList<String> contents,ArrayList<String> reversedContents){
        for (String content : contents) {
            StringBuilder sb = new StringBuilder(content);
            String reversedcontent = sb.reverse().toString();
            reversedContents.add(reversedcontent);
        }
        try (FileWriter writer = new FileWriter("file2.txt")){
            System.out.println("The reversed contents can be found in file2.txt");
            for (String reversedcontent : reversedContents) {
                writer.write(reversedcontent + System.lineSeparator());
            }      
        } catch (IOException e) {
                System.out.println(e.getMessage());
            }
    }
}