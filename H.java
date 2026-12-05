class H  {
    public static void main(String[]args){
        try{
         int a=10,b=2,c;
         c=a/b;
         System.out.println(c);

         int arr[]={12,3,45,67};
          System.out.println(arr[3]);

          String f ="null";
             System.out.println(f.toUpperCase());
        }
        catch(ArithmeticException e){
             System.out.println("Arithmetic Exception");
        }
        catch (ArrayIndexOutOfBoundsException t){
          System.out.println("Array Exception");
        }
        catch(NumberFormatException y){
           System.out.println("y");
        }
        catch(Exception r){
            System.out.println("all exception handled");
        }
}
}