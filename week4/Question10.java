package week4;

import java.io.*;

public class Question10 {

    static void readFile() throws IOException {
        FileReader file = new FileReader("test.txt");
        file.close();
    }

    public static void main(String[] args) {
        try {
            readFile();
            System.out.println("File opened successfully");
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}