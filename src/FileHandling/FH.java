package FileHandling;

import java.io.*;
import java.util.Scanner;
public class FH {
    public static void main(String[] args) throws IOException {
        Scanner sc=new Scanner(System.in);
        System.out.println("Starting My File");
        String path="C:\\Users\\Akhil\\IdeaProjects\\JAVA_TRAINING\\src\\FileHandling\\test.txt";
        File f=new File(path);
        FileReader fr=new FileReader(f);
        BufferedReader br=new BufferedReader(fr);
        //FileWriter fr=new FileWriter(f,true);
        //BufferedWriter br = new BufferedWriter(fr);
        //fw.write("Hello");
        //String inp=sc.nextLine();
        //bw.newLine();
        //bw.write(inp);
        //bw.close();
        //fw.close();
        int ch;
        int c=0;
        while((ch=br.read())!=-1){
            System.out.print((char)ch);
            c++;
        }
        System.out.println(c);

    }
}
