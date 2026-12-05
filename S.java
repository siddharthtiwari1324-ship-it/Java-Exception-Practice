public class S {
    
    public static void main(String []args){
      try{
        int a=10,b=0,c;
        c=a/b;
      System.out.println(c);
      }
      catch(ArithmeticException e){
      System.out.println("Can't divide by zero");
      }
      try{
      int a[]={12,34,56,67};
      System.out.print(a[1]);
      }catch(ArrayIndexOutOfBoundsException e){
  System.out.print(e);
      }
    }
}
