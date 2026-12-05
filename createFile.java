import java.io.*;

public class createFile {
    public static void main(String[] args){
             File f = new File("C:\\Users\\siddh\\OneDrive\\Desktop\\Siddhu.txt");
        try{
           if (f.createNewFile()){
            System.out.print("File successfully created...!");
           }else{
             System.out.print("File already exist...!");
           }
        }
        catch(IOException e){
       System.out.print(e);
        }
    }
}
