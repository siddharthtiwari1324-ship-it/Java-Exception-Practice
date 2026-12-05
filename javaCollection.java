import java.util.ArrayList;

public class javaCollection {
    public static void main(String []args){
        ArrayList<String> name = new ArrayList<String> ();
        name.add("Siddharth");
        name.add("Chotu");
        System.out.println(name);
            name.add("Vaibhav");
         System.out.println(name);
            name.add( 0,"Raju");
        System.out.println(name);
            name.remove(1);
        System.out.println(name);
            name.set( 1 ,"Manish");
        System.out.println(name);
            
        System.out.println(name.get(2));

        name.clear();
        System.out.println(name);


    }
}
