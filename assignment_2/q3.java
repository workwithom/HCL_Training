
import java.io.FileWriter;
import java.io.IOException;

public class q3 {
    public static void main(String[] args) throws IOException {

        FileWriter fw = new FileWriter("student.txt");
        fw.write("File  Handling  ");
        fw.close();
        FileWriter fw2 = new FileWriter("student.txt", true);

        fw2.append(" java is good langg");
        fw2.close();

    }
}
