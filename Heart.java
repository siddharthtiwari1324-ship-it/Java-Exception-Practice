public class Heart {
    public static void main(String[] args) throws InterruptedException{
        int i;
        int j;
        for(i=0;i<=5;i++){
            for(j=0;j<=6;j++){
                if(i==0&&j%3!=0){
            System.out.print("* ");
            Thread.sleep(200);
                }
                else if(i==1&&j%3==0){
                    System.out.print("* ");
                        Thread.sleep(200);
                }
                else if(i-j==2){
              System.out.print("* ");  
                  Thread.sleep(200);
                }
                else if(i+j==8){
                System.out.print("* ");
                    Thread.sleep(200);
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println( );
        
        }
    } 
}
