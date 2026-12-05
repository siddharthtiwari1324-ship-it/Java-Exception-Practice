public class nestedCatch {
    public static void main(String[]args){
        try{
          System.out.println(10/0);
        }
        catch(Exception e){
              System.out.println(e);
              try{ 
              String str = "null";
                System.out.println(str.toUpperCase());
              }
              catch(Exception y){
              System.out.println(y);
              }
        }
          System.out.println("HELLO BROTHER");
    }
}
