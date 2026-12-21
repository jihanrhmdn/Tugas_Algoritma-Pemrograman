import java.util.Arrays;

public class Main {
    static void show(String name, int[] a) {
        System.out.printf("%-10s: %-27s compare=%3d exchange=%3d%n",
                name, Arrays.toString(a), Counter.compare, Counter.exchange);
    }

    static void runSort(String title, int[] data) {
        System.out.println("=== SORT: " + title + " " + Arrays.toString(data) + " ===");
        int[] a;

        a = data.clone(); Counter.reset(); BubbleSort.sort(a);     show("Bubble", a);
        a = data.clone(); Counter.reset(); SelectionSort.sort(a);  show("Selection", a);
        a = data.clone(); Counter.reset(); InsertionSort.sort(a);  show("Insertion", a);
        a = data.clone(); Counter.reset(); ShellSort.sort(a);      show("Shell", a);
        a = data.clone(); Counter.reset(); QuickSort.sort(a);      show("Quick", a);
        a = data.clone(); Counter.reset(); MergeSort.sort(a);      show("Merge", a);
        a = data.clone(); Counter.reset(); BinaryTreeSort.sort(a); show("BinaryTree", a);
        a = data.clone(); Counter.reset(); HeapSort.sort(a);       show("Heap", a);
        a = data.clone(); Counter.reset(); RadixSort.sort(a);      show("Radix", a);
        System.out.println();
    }

    static void showSearch(String name, int index) {
        System.out.printf("  %-16s: indeks=%2d compare=%d%n", name, index, Counter.compare);
    }

    static void runSearch(int[] arr, int key) {
        System.out.println("Cari " + key);
        int r;
        Counter.reset(); r = SequentialSearch.search(arr, key);    showSearch("Sequential", r);
        Counter.reset(); r = SequentialSearch.recursive(arr, key); showSearch("Seq. rekursif", r);
        Counter.reset(); r = BinarySearch.iterative(arr, key);     showSearch("Binary iteratif", r);
        Counter.reset(); r = BinarySearch.recursive(arr, key);     showSearch("Binary rekursif", r);
    }

    public static void main(String[] args) {
        runSort("ACAK", new int[]{64, 25, 12, 22, 11, 90, 5});
        runSort("SUDAH URUT", new int[]{5, 11, 12, 22, 25, 64, 90});
        runSort("TERBALIK", new int[]{90, 64, 25, 22, 12, 11, 5});

        int[] arr = {5, 11, 12, 22, 25, 64, 90};
        System.out.println("=== SEARCH pada " + Arrays.toString(arr) + " ===");
        runSearch(arr, 25);
        runSearch(arr, 99);
    }
}