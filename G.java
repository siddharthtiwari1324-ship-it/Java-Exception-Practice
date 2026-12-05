import java.util.Scanner;
class G {
    public static void main(String [] args){
        int a []=new int[5];
        int max=Integer.MIN_VALUE;
        int secondMax=Integer.MIN_VALUE;
       Scanner r = new Scanner(System.in);
       System.out.print("Enter element in array : ");
       for(int i=0;i<a.length;i++){
           a[i]=r.nextInt();
       }
       for(int i=0;i<a.length;i++){
           if(max<a[i]){
            secondMax=max;
            max=a[i];

           }else if(a[i]>secondMax&&a[i]!=max){
            secondMax=a[i];
           }
           
       }
       System.out.print("Second max : " + secondMax);
      
      r.close();   
    }
}