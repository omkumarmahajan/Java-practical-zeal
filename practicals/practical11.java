import java.io.*;
public class practical11 {
    public static void main(String[] args) throws IOException {
        FileWriter fw = new FileWriter("student.txt");
        fw.write("Hello Shreyas");
        fw.close();

        FileReader fr = new FileReader("student.txt");
        int ch;
        while((ch = fr.read()) != -1){
            System.out.print((char)ch);
        }
        fr.close();
        
    }
    

}
