import java.util.Arrays;
import java.util.Random;

public class InsertionSortDemo {

    // ---------- Part 1: Insertion Sort Implementation ----------

    /**
     * Standard insertion sort on an int array.
     * Stable version: we only move elements that are strictly greater than the key.
     */
    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            // Move elements that are greater than key one position ahead
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }

    // ---------- Helper: timing wrapper ----------

    /** Returns time in nanoseconds taken to sort the copy of the array. */
    public static long timeSort(int[] original) {
        int[] arr = Arrays.copyOf(original, original.length);
        long start = System.nanoTime();
        insertionSort(arr);
        long end = System.nanoTime();
        // quick sanity check
        if (!isSorted(arr)) {
            throw new RuntimeException("Array is not sorted correctly!");
        }
        return end - start;
    }

    public static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) {
                return false;
            }
        }
        return true;
    }

    // ---------- Part 2: Stability Demonstration ----------

    /** Simple record-like class with two fields. */
    static class Person {
        int age;       // primary key for sorting
        String name;   // secondary attribute

        Person(int age, String name) {
            this.age = age;
            this.name = name;
        }

        @Override
        public String toString() {
            return "(" + age + ", " + name + ")";
        }
    }

    /**
     * Stable insertion sort for Person objects, comparing by age.
     * If two people have the same age, their original order is preserved
     * because we only shift elements with age > key.age.
     */
    public static void insertionSort(Person[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Person key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j].age > key.age) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }

    // ---------- Main: build test arrays & print results ----------

    public static void main(String[] args) {
        // Part 2.1: Small array
        int[] small = {5, 2, 4, 6, 1, 3};

        // Part 2.2: Large array
        int[] large = randomArray(5000, 0, 10000);

        // Part 2.3: Nearly sorted array
        int[] nearlySorted = new int[1000];
        for (int i = 0; i < nearlySorted.length; i++) {
            nearlySorted[i] = i;
        }
        // introduce a few small swaps
        swap(nearlySorted, 100, 101);
        swap(nearlySorted, 500, 502);
        swap(nearlySorted, 900, 901);

        // Part 2.4: Reversed array (worst case)
        int[] reversed = new int[1000];
        for (int i = 0; i < reversed.length; i++) {
            reversed[i] = reversed.length - i;
        }

        System.out.println("Small array before: " + Arrays.toString(small));
        insertionSort(small);
        System.out.println("Small array after : " + Arrays.toString(small));
        System.out.println();

        // Timing different scenarios
        long tSmall = timeSort(small);             // already sorted now (best-case like)
        long tLarge = timeSort(large);             // random (average-case)
        long tNearly = timeSort(nearlySorted);     // nearly sorted (best-case)
        long tReversed = timeSort(reversed);       // worst-case

        System.out.println("Timing (nanoseconds):");
        System.out.println("Small (sorted)    : " + tSmall);
        System.out.println("Large (random)    : " + tLarge);
        System.out.println("Nearly sorted     : " + tNearly);
        System.out.println("Reversed (worst)  : " + tReversed);
        System.out.println();

        // Stability demo
        Person[] people = {
                new Person(20, "Alice"),
                new Person(18, "Bob"),
                new Person(20, "Carol"),
                new Person(18, "Dave"),
                new Person(20, "Eve")
        };

        System.out.println("People before sort:");
        System.out.println(Arrays.toString(people));

        insertionSort(people);

        System.out.println("People after sort by age (stable):");
        System.out.println(Arrays.toString(people));
        System.out.println("Notice that Bob comes before Dave (both 18), and");
        System.out.println("Alice, Carol, Eve keep their relative order (all 20).");
    }

    // ---------- Utility methods ----------

    public static int[] randomArray(int size, int min, int max) {
        Random rand = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(max - min + 1) + min;
        }
        return arr;
    }

    public static void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }
}
