package week4;

import java.io.*;

public class Question15 {

    static void method1() throws IOException {
        throw new IOException("File error occurred");
    }

    static void method2() throws IOException {
        method1();
    }

    public static void main(String[] args) {
        try {
            method2();
        } catch (IOException e) {
            System.out.println("Exception handled in main: " + e.getMessage());
        }
    }
}
