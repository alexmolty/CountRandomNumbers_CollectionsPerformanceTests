import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Random;
import java.util.TreeSet;

public class CollectionPerfomanceTests {
    static final int N = 3_000_000;
    final static int[] values = fillArray(N);
    final static int[] valuesToSearch = fillArray(3_000);
    //	Modify the methods so that they return the appropriate collections.
//	Add performance tests for:
//
//	searching for a single element,
//
//	searching for an array of elements,
//
//	removing an array of elements,
//
//	iterating over the collection.
    public static void main(String[] args) {
        System.out.println("====================   add   ====================");
        ArrayList<Integer> arrayList = add_ArrayList(values);
        LinkedList<Integer> linkedList = add_LinkedList(values);
        HashSet<Integer> hashSet = add_HashSet(values);
        LinkedHashSet<Integer> linkedHashSet = add_LinkedHashSet(values);
        TreeSet<Integer> treeSet = add_TreeSet(values);

        System.out.println("==============  contains single  =================");
        containsSingle(arrayList);
        containsSingle(linkedList);
        containsSingle(hashSet);
        containsSingle(linkedHashSet);
        containsSingle(treeSet);

        System.out.println("=============  contains array  ===================");
        containsArray(arrayList, valuesToSearch);
        containsArray(linkedList, valuesToSearch);
        containsArray(hashSet, valuesToSearch);
        containsArray(linkedHashSet, valuesToSearch);
        containsArray(treeSet, valuesToSearch);

        System.out.println("========iterate============");
        iteration(arrayList);
        iteration(linkedList);
        iteration(hashSet);
        iteration(linkedHashSet);
        iteration(treeSet);

        System.out.println("=====remove array=====");
        removeArray(arrayList, valuesToSearch);
        removeArray(linkedList, valuesToSearch);
        removeArray(hashSet, valuesToSearch);
        removeArray(linkedHashSet, valuesToSearch);
        removeArray(treeSet, valuesToSearch);
    }

    private static void removeArray(ArrayList<Integer> integers, int[] valuesToSearch) {
        long start = System.nanoTime();
        for (int v : valuesToSearch) {
            integers.remove(Integer.valueOf(v));
        }
        System.out.println("ArrayList: array removed in " + (System.nanoTime() - start) / 1000 + " µs");
    }
    private static void removeArray(LinkedList<Integer> integers, int[] valuesToSearch) {
        long start = System.nanoTime();
        for (int v : valuesToSearch) {
            integers.remove(Integer.valueOf(v));
        }
        System.out.println("LinkedList: array removed in " + (System.nanoTime() - start) / 1000 + " µs");
    }
    private static void removeArray(HashSet<Integer> integers, int[] valuesToSearch) {
        long start = System.nanoTime();
        for (int v : valuesToSearch) {
            integers.remove(Integer.valueOf(v));
        }
        System.out.println("HashSet: array removed in " + (System.nanoTime() - start) / 1000 + " µs");
    }
    private static void removeArray(LinkedHashSet<Integer> integers, int[] valuesToSearch) {
        long start = System.nanoTime();
        for (int v : valuesToSearch) {
            integers.remove(Integer.valueOf(v));
        }
        System.out.println("LinkedHashSet: array removed in " + (System.nanoTime() - start) / 1000 + " µs");
    }
    private static void removeArray(TreeSet<Integer> integers, int[] valuesToSearch) {
        long start = System.nanoTime();
        for (int v : valuesToSearch) {
            integers.remove(Integer.valueOf(v));
        }
        System.out.println("TreeSet: array removed in " + (System.nanoTime() - start) / 1000 + " µs");
    }

    private static void iteration(ArrayList<Integer> integers) {
        long start = System.nanoTime();
        long sum = 0;
        for (int i : integers) {
            sum += i; // любая операция, для имитации действий каждую итерацию
        }
        System.out.println("ArrayList: iterated in " + (System.nanoTime() - start) / 1000 + " µs");
    }
    private static void iteration(LinkedList<Integer> integers) {
        long start = System.nanoTime();
        long sum = 0;
        for (int i : integers) {
            sum += i; // любая операция, для имитации действий каждую итерацию
        }
        System.out.println("LinkedList: iterated in " + (System.nanoTime() - start) / 1000 + " µs");
    }
    private static void iteration(HashSet<Integer> integers) {
        long start = System.nanoTime();
        long sum = 0;
        for (int i : integers) {
            sum += i; // любая операция, для имитации действий каждую итерацию
        }
        System.out.println("HashSet: iterated in " + (System.nanoTime() - start) / 1000 + " µs");
    }
    private static void iteration(LinkedHashSet<Integer> integers) {
        long start = System.nanoTime();
        long sum = 0;
        for (int i : integers) {
            sum += i; // любая операция, для имитации действий каждую итерацию
        }
        System.out.println("LinkedHashSet: iterated in " + (System.nanoTime() - start) / 1000 + " µs");
    }
    private static void iteration(TreeSet<Integer> integers) {
        long start = System.nanoTime();
        long sum = 0;
        for (int i : integers) {
            sum += i; // любая операция, для имитации действий каждую итерацию
        }
        System.out.println("TreeSet: iterated in " + (System.nanoTime() - start) / 1000 + " µs");
    }

    private static void containsArray(ArrayList<Integer> integers, int[] valuesToSearch) {
        long start = System.nanoTime();
        int count = 0;
        for (int v : valuesToSearch) {
            boolean founded = integers.contains(v);
            if (founded) count++;
        }
        System.out.println("ArrayList: " + count + " elements found in " + (System.nanoTime() - start) / 1000 + " µs");
    }
    private static void containsArray(LinkedList<Integer> integers, int[] valuesToSearch) {
        long start = System.nanoTime();
        int count = 0;
        for (int v : valuesToSearch) {
            boolean founded = integers.contains(v);
            if (founded) count++;
        }
        System.out.println("LinkedList: " + count + " elements found in " + (System.nanoTime() - start) / 1000 + " µs");
    }
    private static void containsArray(HashSet<Integer> integers, int[] valuesToSearch) {
        long start = System.nanoTime();
        int count = 0;
        for (int v : valuesToSearch) {
            boolean founded = integers.contains(v);
            if (founded) count++;
        }
        System.out.println("HashSet: " + count + " elements found in " + (System.nanoTime() - start) / 1000 + " µs");
    }
    private static void containsArray(LinkedHashSet<Integer> integers, int[] valuesToSearch) {
        long start = System.nanoTime();
        int count = 0;
        for (int v : valuesToSearch) {
            boolean founded = integers.contains(v);
            if (founded) count++;
        }
        System.out.println("LinkedHashSet: " + count + " elements found in " + (System.nanoTime() - start) / 1000 + " µs");
    }
    private static void containsArray(TreeSet<Integer> integers, int[] valuesToSearch) {
        long start = System.nanoTime();
        int count = 0;
        for (int v : valuesToSearch) {
            boolean founded = integers.contains(v);
            if (founded) count++;
        }
        System.out.println("TreeSet: " + count + " elements found in " + (System.nanoTime() - start) / 1000 + " µs");
    }



    private static void containsSingle(ArrayList<Integer> integers) {
        int value = values[values.length / 2]; // центральный элемент
        long start = System.nanoTime();
        integers.contains(value);
        System.out.println("ArrayList: single element found in " + (System.nanoTime() - start) / 1000 + " µs");
    }
    private static void containsSingle(LinkedList<Integer> integers) {
        int value = values[values.length / 2]; // центральный элемент
        long start = System.nanoTime();
        integers.contains(value);
        System.out.println("LinkedList: single element found in " + (System.nanoTime() - start) / 1000 + " µs");
    }
    private static void containsSingle(HashSet<Integer> integers) {
        int value = values[values.length / 2]; // центральный элемент
        long start = System.nanoTime();
        integers.contains(value);
        System.out.println("HashSet: single element found in " + (System.nanoTime() - start) / 1000 + " µs");
    }
    private static void containsSingle(LinkedHashSet<Integer> integers) {
        int value = values[values.length / 2]; // центральный элемент
        long start = System.nanoTime();
        integers.contains(value);
        System.out.println("LinkedHashSet: single element found in " + (System.nanoTime() - start) / 1000 + " µs");
    }
    private static void containsSingle(TreeSet<Integer> integers) {
        int value = values[values.length / 2]; // центральный элемент
        long start = System.nanoTime();
        integers.contains(value);
        System.out.println("TreeSet: single element found in " + (System.nanoTime() - start) / 1000 + " µs");
    }


    private static HashSet<Integer> add_HashSet(int[] values) {
        HashSet<Integer> integers = new HashSet<>(N);
        long start = System.nanoTime();
        for (Integer i : values) {
            integers.add(i);
        }
        System.out.println("HashSet: filled in " + (System.nanoTime() - start) / 1000 + " µs");
        return integers;
    }

    private static LinkedHashSet<Integer> add_LinkedHashSet(int[] values) {
        LinkedHashSet<Integer> integers = new LinkedHashSet<>(N);
        long start = System.nanoTime();
        for (Integer i : values) {
            integers.add(i);
        }
        System.out.println("LinkedHashSet: filled in " + (System.nanoTime() - start) / 1000 + " µs");
        return integers;
    }

    private static TreeSet<Integer> add_TreeSet(int[] values) {
        TreeSet<Integer> integers = new TreeSet<>();
        long start = System.nanoTime();
        for (Integer i : values) {
            integers.add(i);
        }
        System.out.println("TreeSet: filled in " + (System.nanoTime() - start) / 1000 + " µs");
        return integers;
    }

    private static LinkedList<Integer> add_LinkedList(int[] values) {
        LinkedList<Integer> integers = new LinkedList<>();
        long start = System.nanoTime();

        for (Integer i : values) {
            integers.add(i);
        }
        System.out.println("LinkedList: filled in " + (System.nanoTime() - start) / 1000 + " µs");
        return integers;
    }

    private static ArrayList<Integer> add_ArrayList(int[] values) {
        ArrayList<Integer> integers = new ArrayList<>(N);
        long start = System.nanoTime();

        for (Integer i : values) {
            integers.add(i);
        }
        System.out.println("ArrayList: filled in " + (System.nanoTime() - start) / 1000 + " µs");
        return integers;
    }

    public static int[] fillArray(int n) {
        int[] arr = new int[n];
        Random r = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = r.nextInt(0, 100_000);
        }
        return arr;
    }
}
