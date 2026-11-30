package Main.assignment3;
import java.util.*;

class q2 {
    public static void main(String[] args) {
        HashSet<Integer> s1 =new HashSet<>();
        s1.add(1);
        s1.add(2);
        s1.add(3);
        s1.add(4);
        HashSet<Integer> s2 =new HashSet<>();
        s2.add(3);
        s2.add(4);
        s2.add(5);
        s2.add(6);

        HashSet<Integer> union = new HashSet<>(s1);
        union.addAll(s2);
        System.out.println("Union: " + union);
        HashSet<Integer> intersection = new HashSet<>(s1);
        intersection.retainAll(s2);
        System.out.println("Intersection: " + intersection);
        HashSet<Integer> difference = new HashSet<>(s1);

        difference.removeAll(s2);
        System.out.println("Difference: " + difference);
    }
}
