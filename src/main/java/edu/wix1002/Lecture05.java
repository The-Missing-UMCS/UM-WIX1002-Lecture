package edu.wix1002;

import edu.wix1002.utils.ConsoleOutput;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Lecture05 {

    private static void title(String text) {
        ConsoleOutput.title(text);
    }

    private static void subtitle(String text) {
        ConsoleOutput.subtitle(text);
    }

    public static void main(String[] args) {
        title("1) Arrays: Declaration, Initialization, and Printing");

        System.out.println("Initialize arrays");
        int[] sampleArray1 = new int[5];                  // default values are 0
        int[] sampleArray2 = {1, 2, 3, 4, 5};             // array literal
        int[] declaredArray;                               // declaration
        declaredArray = new int[]{1, 2, 3, 4, 5};         // assignment with literal

        subtitle("Print array directly (shows memory reference, not contents)");
        System.out.println("sampleArray1: " + sampleArray1); // e.g., [I@6d311334
        System.out.println("sampleArray2: " + sampleArray2); // e.g., [I@682a0b20

        subtitle("Print array using a classic for loop (index-based)");
        System.out.print("sampleArray1: ");
        for (int i = 0; i < sampleArray1.length; i++) {
            System.out.print(sampleArray1[i] + " ");
        }
        System.out.println();
        System.out.print("sampleArray2: ");
        for (int i = 0; i < sampleArray2.length; i++) {
            System.out.print(sampleArray2[i] + " ");
        }
        System.out.println();

        subtitle("Print array using an enhanced for loop (for-each)");
        System.out.print("sampleArray1: ");
        for (int value : sampleArray1) {
            System.out.print(value + " ");
        }
        System.out.println();
        System.out.print("sampleArray2: ");
        for (int value : sampleArray2) {
            System.out.print(value + " ");
        }
        System.out.println();

        subtitle("Print array using Arrays.toString(...)");
        System.out.println("sampleArray1: " + Arrays.toString(sampleArray1));
        System.out.println("sampleArray2: " + Arrays.toString(sampleArray2));

        subtitle("Print array using streams");
        System.out.print("sampleArray1: ");
        Arrays.stream(sampleArray1).forEach(v -> System.out.print(v + " "));
        System.out.println();
        System.out.print("sampleArray2: ");
        Arrays.stream(sampleArray2).forEach(v -> System.out.print(v + " "));
        System.out.println();

        title("2) 2D Arrays (Matrices): Declaration, Initialization, and Printing");

        // Initialize matrices
        int[][] sampleMatrix1 = new int[5][5]; // all zeros
        int[][] sampleMatrix2 = {
            {1, 2, 3, 4, 5},
            {1, 2, 3, 4, 5},
            {1, 2, 3, 4, 5},
            {1, 2, 3, 4, 5},
            {1, 2, 3, 4, 5},
        };

        subtitle("Print matrix variables directly (prints references)");
        System.out.println("sampleMatrix1: " + sampleMatrix1); // e.g., [[I@...
        System.out.println("sampleMatrix2: " + sampleMatrix2);

        subtitle("Print matrix using nested for loops (row by row)");
        System.out.println("sampleMatrix1: ");
        for (int row = 0; row < sampleMatrix1.length; row++) {
            for (int col = 0; col < sampleMatrix1[row].length; col++) {
                System.out.print(sampleMatrix1[row][col] + " ");
            }
            System.out.println(); // newline per row for readability
        }
        System.out.println();
        System.out.println("sampleMatrix2: ");
        for (int row = 0; row < sampleMatrix2.length; row++) {
            for (int col = 0; col < sampleMatrix2[row].length; col++) {
                System.out.print(sampleMatrix2[row][col] + " ");
            }
            System.out.println();
        }

        subtitle("Print matrix using enhanced for loops (for-each)");
        System.out.println("sampleMatrix1: ");
        for (int[] row : sampleMatrix1) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println("sampleMatrix2: ");
        for (int[] row : sampleMatrix2) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }

        subtitle("Print matrix using Arrays.toString(...) (1D view of each row)");
        System.out.println("sampleMatrix1: ");
        System.out.println(Arrays.toString(sampleMatrix1));
        System.out.println("sampleMatrix2: ");
        System.out.println(Arrays.toString(sampleMatrix2));

        subtitle("Print matrix using Arrays.deepToString(...)");
        System.out.println("sampleMatrix1: ");
        System.out.println(Arrays.deepToString(sampleMatrix1));
        System.out.println("sampleMatrix2: ");
        System.out.println(Arrays.deepToString(sampleMatrix2));

        subtitle("Print matrix row by row using Arrays.toString(...)");
        System.out.println("sampleMatrix1: ");
        for (int[] row : sampleMatrix1) {
            System.out.println(Arrays.toString(row));
        }
        System.out.println();
        System.out.println("sampleMatrix2: ");
        for (int[] row : sampleMatrix2) {
            System.out.println(Arrays.toString(row));
        }

        subtitle("Print matrix using streams");
        System.out.println("sampleMatrix1: ");
        Arrays.stream(sampleMatrix1)
            .forEach(row -> {
                Arrays.stream(row).forEach(v -> System.out.print(v + " "));
                System.out.println();
            });
        System.out.println();
        System.out.println("sampleMatrix2: ");
        Arrays.stream(sampleMatrix2)
            .forEach(row -> {
                Arrays.stream(row).forEach(v -> System.out.print(v + " "));
                System.out.println();
            });
        System.out.println();

        title("3) Length Properties (Arrays and Matrices)");

        System.out.println("Number of elements in sampleArray1 = " + sampleArray1.length);
        System.out.println("Number of elements in sampleArray2 = " + sampleArray2.length);

        System.out.println("Number of rows in sampleMatrix1 = " + sampleMatrix1.length);
        System.out.println("Number of rows in sampleMatrix2 = " + sampleMatrix2.length);

        subtitle("Jagged matrix (rows can have different lengths)");
        int[][] sampleMatrix3 = new int[5][]; // columns unspecified
        for (int row = 0; row < sampleMatrix3.length; row++) {
            sampleMatrix3[row] = new int[row + 1]; // row 0 has 1 col, row 1 has 2 cols, ...
        }
        for (int[] row : sampleMatrix3) {
            System.out.println(Arrays.toString(row));
        }

        title("4) Updating and Reading Elements");

        subtitle("Update specific elements in an array");
        int[] sampleArray4 = {1, 2, 3, 4, 5};
        System.out.println("Before : " + Arrays.toString(sampleArray4));
        sampleArray4[0] = 10;
        sampleArray4[1] = 20;
        System.out.println("After  : " + Arrays.toString(sampleArray4));

        subtitle("✅ Update elements using a classic for loop (mutates the array)");
        int[] sampleArray5 = {1, 2, 3, 4, 5};
        System.out.println("Before : " + Arrays.toString(sampleArray5));
        for (int i = 0; i < sampleArray5.length; i++) {
            sampleArray5[i] = sampleArray5[i] * 2;
        }
        System.out.println("After  : " + Arrays.toString(sampleArray5));

        subtitle("❌ Attempting to update using an enhanced for loop does NOT work");
        int[] sampleArray6 = {1, 2, 3, 4, 5};
        System.out.println("Before : " + Arrays.toString(sampleArray6));
        for (int value : sampleArray6) {
            // 'value' is a copy — modifying it does NOT change the original array
            value = value * 2;
        }
        System.out.println("After  : " + Arrays.toString(sampleArray6)); // unchanged

        subtitle("Access elements by index");
        int[] sampleArray7 = {1, 2, 3, 4, 5};
        int sampleValue1 = sampleArray7[0];
        int sampleValue2 = sampleArray7[1];
        System.out.println("sampleArray7[0] = " + sampleValue1);
        System.out.println("sampleArray7[1] = " + sampleValue2);

        subtitle("Naming conventions");
        // ❌ Don't
        int badNamingArray[];          // array brackets after the name is discouraged
        // ✅ Do
        int[] betterNamingArray;       // brackets with the type is the standard style

        title("5) Bubble Sort Variants");

        int[] array;

        subtitle("Bubble Sort (Ascending) — basic version");
        array = new int[]{5, 7, 9, 0, 1, 2};
        System.out.println("Before: " + Arrays.toString(array));
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length - 1; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
        System.out.println("After : " + Arrays.toString(array));

        subtitle("Bubble Sort (Descending) — basic version");
        array = new int[]{5, 7, 9, 0, 1, 2};
        System.out.println("Before: " + Arrays.toString(array));
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length - 1; j++) {
                if (array[j] < array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
        System.out.println("After : " + Arrays.toString(array));

        subtitle("Enhanced Bubble Sort (Ascending) — stops early if already sorted");
        array = new int[]{5, 7, 9, 0, 1, 2};
        System.out.println("Before: " + Arrays.toString(array));
        for (int i = 0; i < array.length; i++) {
            boolean hasSwap = false;
            for (int j = 0; j < array.length - 1 - i; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    hasSwap = true;
                }
            }
            if (!hasSwap) {
                break; // no swaps => array is sorted
            }
        }
        System.out.println("After : " + Arrays.toString(array));

        subtitle("Enhanced Bubble Sort (Descending) — stops early if already sorted");
        array = new int[]{5, 7, 9, 0, 1, 2};
        System.out.println("Before: " + Arrays.toString(array));
        for (int i = 0; i < array.length; i++) {
            boolean hasSwap = false;
            for (int j = 0; j < array.length - 1 - i; j++) {
                if (array[j] < array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    hasSwap = true;
                }
            }
            if (!hasSwap) {
                break;
            }
        }
        System.out.println("After : " + Arrays.toString(array));

        title("6) Searching: Linear vs Binary Search");

        // IMPORTANT: Binary search requires a sorted (ascending) array.
        int[] searchArray = {5, 7, 9, 0, 1, 2};
        Arrays.sort(searchArray); // ensure ascending order
        int targetValue = 5;
        int targetIndex = -1; // -1 indicates not found

        System.out.println("Array for searching (ascending): " + Arrays.toString(searchArray));

        subtitle("Linear search (O(n))");
        for (int i = 0; i < searchArray.length; i++) {
            if (searchArray[i] == targetValue) {
                targetIndex = i;
                break;
            }
        }
        System.out.println("Linear Search: target index = " + targetIndex);

        subtitle("Binary search (O(log n)) on ascending array");
        int low = 0, high = searchArray.length - 1;
        targetIndex = -1; // reset
        while (low <= high) {
            int mid = low + (high - low) / 2; // avoids potential overflow
            if (searchArray[mid] == targetValue) {
                targetIndex = mid;
                break;
            }
            if (searchArray[mid] > targetValue) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        System.out.println("Binary Search: target index = " + targetIndex);

        title("7) List and ArrayList Basics");

        List<Integer> list;

        subtitle("Create and access elements");
        list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        System.out.println("Elements in list: " + list);
        System.out.println("list.get(0)  = " + list.get(0));
        System.out.println("list.get(1)  = " + list.get(1));
        System.out.println("list.get(2)  = " + list.get(2));
        // getFirst() / getLast() are available when List implements SequencedCollection (Java 21+).
        System.out.println("list.getFirst() = " + list.getFirst());
        System.out.println("list.getLast()  = " + list.getLast());
        System.out.println("list.size()     = " + list.size());

        title("8) Built-in Sorting (Collections.sort / Arrays.sort)");

        subtitle("Sorting a List<Integer>");
        list = new ArrayList<>(Arrays.asList(5, 4, 9, 3, 8));
        System.out.println("Before: " + list);
        Collections.sort(list); // ascending natural order
        System.out.println("After : " + list);

        subtitle("Sorting an int[] with Arrays.sort");
        int[] toSort = {5, 7, 9, 0, 1, 2};
        System.out.println("Before: " + Arrays.toString(toSort));
        Arrays.sort(toSort); // ascending
        System.out.println("After : " + Arrays.toString(toSort));

        System.out.println("\n" + "✓".repeat(3) + " Demo complete.");
    }
}
