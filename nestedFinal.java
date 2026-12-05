public class nestedFinal {
    public static void main(String[] args ){
        try{
            String S = "SID";
            System.out.println(S.toLowerCase());
        }
        catch(NullPointerException n){
           System.out.println(n);
        }
        finally{
            
            try{

                    System.out.println(10/0);
            }catch(ArithmeticException e){
                  System.out.println(e);
            }
            finally{
              System.out.println("Hello Sid");
            }
            int a[] = {12,23,45,56,77};

             System.out.println(a[4]);
        }
        int a[] = {12,23,45,56,77};

             System.out.println(a[3]);
    }
}
