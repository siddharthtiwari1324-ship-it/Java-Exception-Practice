import java.util.Scanner;
class DIamond {
   public static void main(String [] args ){
    Scanner ref = new Scanner (System.in);
    System.out.print("Enter number : ");
    int n = ref.nextInt();
    int s=0,c;
    c=n;
    while (n!=0){
     int r = n%10;
    s=s*10+r;
    n=n/10;
    }
    if(c==s){
    System.out.print("Palindrome number : " + s);
    } else{
     System.out.print("Not an Palindrome number : " + s);
    }
      ref.close();
   }
}