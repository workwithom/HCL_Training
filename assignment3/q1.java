package Main.assignment3;
import java.util.*;

class q1 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("rahul");
        list.add("A");
        list.add("B");
        list.add("C");
        list.add("D");
        System.out.println(list.get(2));
        list.set(1, "akash");
        System.out.println(list);
        list.remove("D");
        System.out.println(list);
        System.out.println(list.contains("C"));
        System.out.println(list.size());
    }
}
