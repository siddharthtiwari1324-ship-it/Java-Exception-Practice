import java.io.*;
public class Pr {
    public static void main(String[] args ){
       
        try{
            FileOutputStream f = new FileOutputStream("C:\\Users\\siddh\\OneDrive\\Desktop\\C.txt");
             try{
             f.write("Java is the programming language".getBytes());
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

