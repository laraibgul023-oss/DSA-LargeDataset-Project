
import java.io.*;
import java.util.*;

public class Main {

    static final int SMALL_SAMPLE = 10000;

    // Read original CSV dataset
    public static long[] readDataset(String fileName) throws IOException {
        ArrayList<Long> data = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            br.readLine();

            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                data.add((long) Double.parseDouble(values[0]));
            }
        }

        long[] arr = new long[data.size()];

        for (int i = 0; i < data.size(); i++) {
            arr[i] = data.get(i);
        }

        return arr;
    }

    // Bubble Sort
    public static void bubbleSort(long[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    long temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped) break;
        }
    }

    // Selection Sort
    public static void selectionSort(long[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int min = i;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[min]) min = j;
            }

            long temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }
    }

    // Insertion Sort
    public static void insertionSort(long[] arr) {
        for (int i = 1; i < arr.length; i++) {
            long key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }

    // Merge Sort
    public static void mergeSort(long[] arr, int left, int right) {
        if (left >= right) return;

        int mid = left + (right - left) / 2;

        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    public static void merge(long[] arr, int left, int mid, int right) {
        long[] temp = new long[right - left + 1];

        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) temp[k++] = arr[i++];
            else temp[k++] = arr[j++];
        }

        while (i <= mid) temp[k++] = arr[i++];
        while (j <= right) temp[k++] = arr[j++];

        for (i = 0; i < temp.length; i++) {
            arr[left + i] = temp[i];
        }
    }

    // Quick Sort
    public static void quickSort(long[] arr, int low, int high) {
        if (low >= high) return;

        long pivot = arr[low + (high - low) / 2];

        int lt = low, i = low, gt = high;

        while (i <= gt) {
            if (arr[i] < pivot) {
                long temp = arr[lt];
                arr[lt++] = arr[i];
                arr[i++] = temp;
            } else if (arr[i] > pivot) {
                long temp = arr[i];
                arr[i] = arr[gt];
                arr[gt--] = temp;
            } else {
                i++;
            }
        }

        quickSort(arr, low, lt - 1);
        quickSort(arr, gt + 1, high);
    }

    // Heap Sort
    public static void heapSort(long[] arr) {
        int n = arr.length;

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        for (int i = n - 1; i > 0; i--) {
            long temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
        }
    }

    public static void heapify(long[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest]) largest = left;
        if (right < n && arr[right] > arr[largest]) largest = right;

        if (largest != i) {
            long temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            heapify(arr, n, largest);
        }
    }

    // Save sorted CSV
    public static void saveSortedData(long[] arr, String fileName)
            throws IOException {

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println("Time");

            for (long value : arr) {
                writer.println(value);
            }
        }
    }

    // Run sorting algorithm
    public static void runSort(
            String name, long[] data, int number) throws IOException {

        long[] arr = data.clone();

        long start = System.nanoTime();

        switch (number) {
            case 0: bubbleSort(arr); break;
            case 1: selectionSort(arr); break;
            case 2: insertionSort(arr); break;
            case 3: mergeSort(arr, 0, arr.length - 1); break;
            case 4: quickSort(arr, 0, arr.length - 1); break;
            case 5: heapSort(arr); break;
        }

        long end = System.nanoTime();

        double ms = (end - start) / 1_000_000.0;

        saveSortedData(arr, "sorted_" + number + ".csv");

        System.out.println(name + " completed!");
        System.out.println("Records: " + arr.length);
        System.out.println("Time: " + ms + " ms");
        System.out.println("-------------------------");
    }

    // Read sorted output file
    public static long[] readSortedFile(String fileName) throws IOException {
        ArrayList<Long> data = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            br.readLine();

            while ((line = br.readLine()) != null) {
                data.add(Long.parseLong(line.trim()));
            }
        }

        long[] arr = new long[data.size()];

        for (int i = 0; i < data.size(); i++) {
            arr[i] = data.get(i);
        }

        return arr;
    }

    // Binary Search
    public static int binarySearch(long[] arr, long target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) return mid;
            if (arr[mid] < target) low = mid + 1;
            else high = mid - 1;
        }

        return -1;
    }

    // BST Node
    static class Node {
        long data;
        Node left, right;

        Node(long data) {
            this.data = data;
        }
    }

    // BST insertion
    public static Node insert(Node root, long value) {
        if (root == null) return new Node(value);

        Node current = root;

        while (true) {
            if (value < current.data) {
                if (current.left == null) {
                    current.left = new Node(value);
                    break;
                }
                current = current.left;
            } else if (value > current.data) {
                if (current.right == null) {
                    current.right = new Node(value);
                    break;
                }
                current = current.right;
            } else {
                break;
            }
        }

        return root;
    }

    // BST Search
    public static boolean bstSearch(Node root, long target) {
        Node current = root;

        while (current != null) {
            if (current.data == target) return true;

            if (target < current.data) current = current.left;
            else current = current.right;
        }

        return false;
    }

    // Main method
    public static void main(String[] args) {

        try {
            long[] original = readDataset("creditcard.csv");

            System.out.println("DATASET LOADED SUCCESSFULLY");
            System.out.println("Total records: " + original.length);
            System.out.println("=========================");

            // Sorting
            long[] sample = Arrays.copyOf(
                original, Math.min(SMALL_SAMPLE, original.length)
            );

            runSort("Bubble Sort", sample, 0);
            runSort("Selection Sort", sample, 1);
            runSort("Insertion Sort", sample, 2);

            runSort("Merge Sort", original, 3);
            runSort("Quick Sort", original, 4);
            runSort("Heap Sort", original, 5);

            // Binary Search: include file-reading time
            System.out.println("BINARY SEARCH");

            long start = System.nanoTime();

            long[] sortedData = readSortedFile("sorted_5.csv");
            int position = binarySearch(sortedData, 100);

            long end = System.nanoTime();

            System.out.println("Target: 100");
            System.out.println("Position: " + position);
            System.out.println("Read + Search Time: "
                    + (end - start) / 1_000_000.0 + " ms");

            // Build BST and search
            System.out.println("=========================");
            System.out.println("BINARY SEARCH TREE");

            long bstStart = System.nanoTime();

            Node root = null;

            for (long value : original) {
                root = insert(root, value);
            }

            long bstBuildEnd = System.nanoTime();

            boolean found = bstSearch(root, 100);

            long bstEnd = System.nanoTime();

            System.out.println("Target: 100");
            System.out.println("Found: " + found);
            System.out.println("BST Build Time: "
                    + (bstBuildEnd - bstStart) / 1_000_000.0 + " ms");
            System.out.println("BST Search Time: "
                    + (bstEnd - bstBuildEnd) / 1_000_000.0 + " ms");

            System.out.println("=========================");
            System.out.println("PROJECT COMPLETED!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
