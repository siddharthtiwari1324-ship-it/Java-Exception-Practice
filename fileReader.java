import java.io.File;
import java.io.IOException;

import java.util.Scanner;

public class fileReader {
    public static void main(String[] args ){
        try{
        File r = new File("C:\\Users\\siddh\\OneDrive\\Desktop\\SID.txt");
         Scanner f = new Scanner(r);
         while(f.hasNextLine())
            {
                System.out.println(f.hasNextLine());
   System.out.println(f.nextLine());
   System.out.println(f.hasNextLine());

         }
         f.close();
        }
        catch(IOException e)
        {
        System.out.print(e);
        }
    }
}
