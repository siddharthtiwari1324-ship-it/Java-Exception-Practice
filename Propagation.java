public class Propagation {
    public static void main (String [] args ){
        try{
         m1();
        }
        catch(ArithmeticException e){
            System.out.print("Exception handled !");
        }
    }
  public static void  m1(){
        m2();
    }
  public static void   m2()
    {
    System.out.print(10/0);
    }

}
