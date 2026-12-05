import java.io.File;

public class getInfo {
    public static void main(String [] args){
        File f = new File("C:\\Users\\siddh\\OneDrive\\Desktop\\Siddhu.txt");
        if(f.exists()){
       System.out.println("File name : " + f.getName());
       System.out.println("File Location : " + f.getAbsolutePath());
       System.out.println("File Size : " + f.length());
       System.out.println("File Writable : " + f.canWrite());
       System.out.println("File Readable : " + f.canRead());
       System.out.println("File removes : " + f.delete());
        }else{
         System.out.println("File doesn't exists");
        }
    }
}
