public class ReverseString {
    public static void main(String[] args){
        String str,str2;
        int l;
         str = "String Ko reserve kr ";
         str2="";
        l=str.length();
        for(int i=l-1;i>=0;i--){
           str2 = str2 + str.charAt(i);
        }
 System.out.print(str2);
    }
}
