package SED.SER;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        SER s=new SER(1,"Akhil");
        s.display();

        String path="C:\\Users\\Akhil\\IdeaProjects\\JAVA_TRAINING\\src\\SED\\SER\\F1.txt";
        FileOutputStream fos=new FileOutputStream(path);
        ObjectOutputStream oos=new ObjectOutputStream(fos);
        oos.writeObject(s);
        oos.close();
        fos.close();

    }
}
