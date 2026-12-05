public class Kunal {
   static boolean isVowel(char c){
      if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='U'){
        return true;
      }else {
        return false;
      }
    }
    public static void main(String [] args ) {
         String s="Hello";
         char[]ch=s.toCharArray();
         int n= s.length();
         int i=0;
         int j =n-1;
         while(i<j){
          if(!isVowel(ch[i])){
             i++;
          }else if(!isVowel(ch[j])){
       j--;
          }else{               // both are vowels
              char temp = ch[i];
              ch[i]=ch[j];
              ch[j]= temp;
              i++;
              j--;
          }
         }
         System.out.println(new String (ch));   
    }
}
