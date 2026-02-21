import java.util.*;
import java.util.function.Consumer;

public class CollectionPerformanceTestsAIOptimized {
    static final int N = 3_000_000;
    static final int[] values = fillArray(N);
    static final int[] valuesToSearch = fillArray(3_000);

    public static void main(String[] args) {
        // Создаем список коллекций для тестирования
        List<Collection<Integer>> collections = List.of(
                new ArrayList<>(),
                new LinkedList<>(),
                new HashSet<>(),
                new LinkedHashSet<>(),
                new TreeSet<>()
        );

        // 1. Заполнение (Add)
        runTest("ADD (filling)", collections, c -> {
            for (int v : values) c.add(v);
        });

        // 2. Поиск одного элемента (середина исходного массива)
        int singleValue = values[N / 2];
        runTest("CONTAINS SINGLE", collections, c -> c.contains(singleValue));

        // 3. Поиск массива элементов
        runTest("CONTAINS ARRAY", collections, c -> {
            for (int v : valuesToSearch) c.contains(v);
        });

        // 4. Итерация
        runTest("ITERATION", collections, c -> {
            long sum = 0;
            for (int i : c) sum += i;
        });

        // 5. Удаление массива элементов
        runTest("REMOVE ARRAY", collections, c -> {
            for (int v : valuesToSearch) c.remove(v);
        });
    }

    /**
     * Универсальный метод для замера времени.
     * @param label Название теста
     * @param collections Список коллекций
     * @param action Действие, которое нужно выполнить над коллекцией
     */
    private static void runTest(String label, List<Collection<Integer>> collections, Consumer<Collection<Integer>> action) {
        System.out.println("\n=== " + label + " ===");
        for (Collection<Integer> c : collections) {
            String className = String.format("%-15s", c.getClass().getSimpleName());
            long start = System.nanoTime();

            action.accept(c);

            long duration = (System.nanoTime() - start) / 1000;
            System.out.println(className + " : " + duration + " µs");
        }
    }

    public static int[] fillArray(int n) {
        Random r = new Random();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = r.nextInt(100_000);
        }
        return arr;
    }
}