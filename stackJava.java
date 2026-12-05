import java.util.Stack;
public class stackJava {
    public static void main(String[] args ){
        Stack<String> name = new Stack<>();
        name.push("SID");
        name.push("Surya");
        name.push("Ashish");
        System.out.println(name);
        name.pop();//Last IN First Out
        System.out.println(name);



    }
}
