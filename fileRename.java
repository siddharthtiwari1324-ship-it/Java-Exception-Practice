import java.io.File;

public class fileRename {
    public static void main(String[] args ){
        File f = new File("C:\\Users\\siddh\\OneDrive\\Desktop\\Sid.txt");
         File r = new File("C:\\Users\\siddh\\OneDrive\\Desktop\\Vaibhav.txt");
         if(f.exists()){
            System.out.println(f.renameTo(r));
         }else{
          System.out.println("File doesn't exist.");
         }
    }
}
