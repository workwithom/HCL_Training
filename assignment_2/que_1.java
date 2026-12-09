
import java.io.File;
import java.io.IOException;

public class que_1 {
    public static void main(String[] args) throws IOException {

        File f = new File("student.txt");
            boolean exist = f.createNewFile();
            if (!exist ) {
                System.out.println("File created successfully.");
            }else {
                System.out.println("exists");
            }
    }
}
