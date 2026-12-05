public class NPE {
public static void main(String[] args ){
     String str ="123";
     try{
        int a=Integer.parseInt(str);
        System.out.print(a);
     }
     catch(NumberFormatException e){
        System.out.print("Not converted in integer.");
     }
}
    
}
