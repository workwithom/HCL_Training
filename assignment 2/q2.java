import java.io.File;

public class q2 {
    public static void main(String[] args) {

        File f = new File("student.txt");
        System.out.println("File Name: " + f.getName());
        System.out.println("File Path: " + f.getPath());


        System.out.println("Absolute Path: " + f.getAbsolutePath());
    }
}