import com.sun.source.tree.Tree;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

public class RandomNumbers {
    public static Map<Integer, Integer> countRandomNumbers(int min, int max, int quantity) {
        if (min >= max) throw new IllegalArgumentException("min must be less than max");
        if (quantity <= 0) throw new IllegalArgumentException("quantity must be greater than 0");
        Random generator = new Random();
        TreeMap<Integer, Integer> map = new TreeMap<>();
        for (int i = 0; i < quantity; i++) {
            int randomNumber = generator.nextInt(min, max + 1);
            map.put(randomNumber, map.getOrDefault(randomNumber, 0) + 1);
        }
        return map;
    }
    public static void main(String[] args) {
        var map = countRandomNumbers(1, 10, 100);
        System.out.println(map);
    }
}
