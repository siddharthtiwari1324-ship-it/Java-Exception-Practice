import java.io.*;

public class fileOut {
    public static void main(String[] args ){
       
        try{
             FileWriter f = new FileWriter("C:\\Users\\siddh\\OneDrive\\Desktop\\Sid.txt");
             try{
             f.write("Java is the programming language");
             }
            finally{
              f.close();
            }
        System.out.println("Data written in file ");
        }
        catch(IOException e){
       System.out.println(e);
        }
    }
}
