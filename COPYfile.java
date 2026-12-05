import java.io.*;

public class COPYfile {
    public static void main(String [] args ) throws IOException{
        FileInputStream f = new FileInputStream("C:\\Users\\siddh\\OneDrive\\Desktop\\Vaibhav.txt");
         FileOutputStream r = new FileOutputStream("C:\\Users\\siddh\\OneDrive\\Desktop\\SID.txt");
         int i ;
         
         while ((i=f.read())!=-1){
              r.write((char)i);
         }
         System.out.print("DATA TRANSFERED SUCCESSFULLY");
         f.close();
         r.close();
    }
}
