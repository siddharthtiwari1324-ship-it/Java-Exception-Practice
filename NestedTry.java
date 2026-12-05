public class NestedTry {
    public static void main(String[]args ){
        try{
            /* System.out.println(10/0); *///itna hi chala bss
            try{
             int arr[] = {12,23,45};
             System.out.println(arr[3]);
            }
            catch(ArrayIndexOutOfBoundsException e){
                System.out.println(e);
            }
            System.out.println(10/0);//pura code chla warna condition 1 wla chlaye toh humne phir try catch wla nested loop bnaya hi kyu hai
        }
        catch(ArithmeticException e){
      System.out.println(e);
        }
        System.out.println("Kedarnath");
    }
}
