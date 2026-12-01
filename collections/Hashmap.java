package collections;

import java.util.HashMap;
import java.util.Map;

public class Hashmap {
    static void main() {
        Map<Character, Integer> map = new HashMap<>();
        String s = "apple";

        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for(Map.Entry<Character,Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue() );
        }
    }
}