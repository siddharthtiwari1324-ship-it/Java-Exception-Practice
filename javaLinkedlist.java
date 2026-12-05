import java.util.LinkedList;
public class javaLinkedlist {
    public static void main(String [] args ){
        LinkedList<String>  name = new LinkedList<String>();
        name.add("Siddharth");
        name.add("Rishit");
        name.add("Kunal");
        System.out.println(name);
        name.remove(1);//naturally ek ek krke shuru se number delete krta hai unless ander position na di jaae tb tk
        System.out.println(name);
        name.addFirst("Raju");
         System.out.println(name);
         name.addLast("Vaibhav");
         System.out.println(name);
         for (String str : name){
           System.out.println(str);

         }
    }
}
