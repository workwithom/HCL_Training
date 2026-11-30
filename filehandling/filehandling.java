package Main.filehandling;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class filehandling  {
    static void main() throws IOException {
        File f1 = new File("abc.txt");
        //boolean create = f1.createNewFile();
        FileReader fr1 = new FileReader(f1);
        //System.out.println(create);
        System.out.println(f1.getName());
        System.out.println(f1.exists());
        System.out.println(f1.getAbsolutePath());
        System.out.println(f1.getPath());
        System.out.println(f1.length());

        //FileWriter fw1 = new FileWriter("abc.txt");
        //fw1.write("hello world!");
        //fw1.append("flappy disk");

        //for(int i = 0 ; i < 5 ; i++) {
        //    fw1.write(" ajay");
        //}
        //fw1.close();

        int n;
        while ((n = fr1.read()) != -1) {
            System.out.print((char) n);
        }
        fr1.close();

    }


}


