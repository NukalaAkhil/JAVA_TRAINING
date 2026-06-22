package FileHandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class FH2 {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Starting My File");
        String path = "C:\\Users\\Akhil\\IdeaProjects\\JAVA_TRAINING\\src\\FileHandling\\test.txt";
        File f1 = new File(path);
        File f2=new File("C:\\Users\\Akhil\\IdeaProjects\\JAVA_TRAINING\\src\\FileHandling\\test2.txt");

        FileInputStream fis1= new FileInputStream(f1);
        FileOutputStream fos2=new FileOutputStream(f2);

        int ch;
        while((ch=fis1.read())!=-1){
            System.out.print((char)ch);
            fos2.write(ch);
        }
        fis1.close();
        fos2.close();

    }
}
