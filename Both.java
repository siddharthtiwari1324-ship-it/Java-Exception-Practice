public class Both {
    public static void myWait() throws InterruptedException {
        for(int i =1;i<=10;i++){
          System.out.println (i);
          Thread.sleep(10);
        }
    }
    public static void main (String [] args ) {
        try{
        myWait();
        System.out.println(10/0);
        }catch(Exception e){
        System.out.println("Exception handled!");
        }
       System.out.print("Show time");
    }
}
