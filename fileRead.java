import java.io.*;
public class fileRead {
    public static void main(String [] args ){
        try{
            BufferedReader r = new BufferedReader( new FileReader("C:\\Users\\siddh\\OneDrive\\Desktop\\Sid.txt"));
            try{
                int i;
                while((i=r.read())!=-1){
             System.out.print((char)i);
                }
             
            }
            finally{
             r.close();
             
            }
        }
        catch(IOException w)
        {
       System.out.println(w);
        }
    }
}
