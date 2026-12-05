public class Handling {
    public static void main(String[] args ){
        try{
            System.out.println("Hello");
            int a=10,b=2,c;
            c=a/b;
           System.out.println(c);
           System.out.println("I am calling you.");
        }
        catch(ArithmeticException e){
           System.out.println(e);
        }
        finally{
         System.out.println("Some stuff at work");
        }
             System.out.println("Random");
    }
}
