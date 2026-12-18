package week2;

interface MyReadable {

    void read();
}

interface MyWritable {

    void write();
}

class MyBook implements MyReadable, MyWritable {

    public void read() {
        System.out.println("Reading a book.");
    }

    public void write() {
        System.out.println("Writing a book.");
    }
}

public class ques11 {

    public static void main(String[] args) {

        MyBook b = new MyBook();

        b.read();
        b.write();
    }
}
