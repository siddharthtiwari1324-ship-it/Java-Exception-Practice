public class Test {
    void div(int a, int b) throws ArithmeticException  {
        if(b==0){
        throw new ArithmeticException();
        }else{
        int c = a/b;
        System.out.println(c);
        }
    }
}
class Demo{
    public static void main(String[]args){
       Test t = new Test ();
        try{
        t.div(20,0);
    }
        catch(ArithmeticException e){
            System.out.println("The value of b is zero");
        }
    }
}
