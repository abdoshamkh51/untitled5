package taskEx10;
import java.io.FileReader;
import java.io.IOException;

public class task10 {

    public static void readFile() throws IOException {

        FileReader reader = new FileReader("example.txt");

        int character;

        while ((character = reader.read()) != -1) {
            System.out.print((char) character);
        }

        reader.close();
    }
    public static void main(String[] args) {


        try {
            readFile();
        } catch (IOException e) {
            System.out.println("Error while reading the file.");
        }
    }
}







