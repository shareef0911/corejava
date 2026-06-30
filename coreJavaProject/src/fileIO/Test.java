package fileIO;
import java.io.File;
import java.io.IOException;

public class Test {
    public static void main(String[] args) {

        File f = new File("C:\\Users\\SHAIK RAFI AHMMED\\Baji Shareef\\baji.pdf");

        try {
            if (f.createNewFile()) {
                System.out.println("File Created Successfully");
            } else {
                System.out.println("File Already Exists");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}