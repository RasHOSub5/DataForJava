/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Core;

import java.util.Arrays;

/**
 * The {@code Sorting} class provides static implementations of a variety of
 * fundamental sorting algorithms for integer arrays. Each algorithm arranges
 * the elements of an input array in ascending order and can optionally print
 * intermediate steps for visualization and educational purposes.
 *
 * <p>
 * Supported algorithms include:
 * <ul>
 * <li>{@link #bubbleSort(int[])} — Bubble Sort</li>
 * <li>{@link #insertionSort(int[])} — Insertion Sort</li>
 * <li>{@link #selectionSort(int[])} — Selection Sort</li>
 * <li>{@link #shellShort(int[])} — Shell Sort</li>
 * <li>{@link #mergeSort(int[])} — Merge Sort</li>
 * <li>{@link #quickSort(int[], int, int)} — Quick Sort</li>
 * <li>{@link #heapSort(int[])} — Heap Sort</li>
 * <li>{@link #radixSort(int[])} — Radix Sort (LSD, base 10)</li>
 * </ul>
 *
 * <p>
 * Additionally, this class includes several utility and helper methods:
 * <ul>
 * <li>{@link #isSorted(int[])} — verifies if an array is sorted</li>
 * <li>{@link #printArray(int[])} — prints arrays in a formatted layout</li>
 * <li>Private helpers such as {@code heapify}, {@code merge},
 * {@code partition}, and {@code countingSortByDigit} for internal use</li>
 * </ul>
 *
 * <p>
 * <b>Educational Usage:</b>
 * This class is designed for teaching and demonstration of algorithmic
 * concepts. Most methods print intermediate array states to illustrate how each
 * sorting algorithm progressively organizes data.
 *
 * <p>
 * <b>Example Usage:</b>
 * <pre>{@code
 * int[] values = {38, 27, 43, 3, 9, 82, 10};
 * Sorting.mergeSort(values);
 * Sorting.printArray(values); // prints the sorted result
 * }</pre>
 *
 * <p>
 * All algorithms assume valid integer arrays as input. The class is stateless
 * and thread-safe, since all methods are static.
 *
 * @author Rashid
 */
public class Sorting {

    /**
     * Sorts the specified array using the Bubble Sort algorithm.
     * <p>
     * The algorithm repeatedly traverses the array, swapping adjacent elements
     * that are out of order, until the entire array is sorted.
     *
     * @param V the array to be sorted
     * @return the sorted array
     */
    public static int[] bubbleSort(int[] V) {
        for (int i = 0; i < V.length; i++) {
            printArray(V);
            for (int j = 0; j < V.length - 1; j++) {
                if (V[j] > V[j + 1]) {
                    int aux = V[j];
                    V[j] = V[j + 1];
                    V[j + 1] = aux;
                }
            }
        }
        return V;
    }

    /**
     * Sorts the specified array using the Insertion Sort algorithm.
     * <p>
     * The algorithm builds a sorted subarray one element at a time by inserting
     * each new element into its proper place.
     *
     * @param V the array to be sorted
     * @return the sorted array
     */
    public static int[] insertionSort(int[] V) {
        for (int i = 1; i < V.length; i++) {
            printArray(V);
            int aux = V[i];
            int j = i - 1;
            while (j >= 0 && V[j] > aux) {
                V[j + 1] = V[j];
                j--;
            }
            V[j + 1] = aux;
        }
        return V;
    }

    /**
     * Sorts the specified array using the Selection Sort algorithm.
     * <p>
     * The algorithm repeatedly finds the smallest element from the unsorted
     * portion of the array and swaps it with the first unsorted element.
     *
     * @param V the array to be sorted
     * @return the sorted array
     */
    public static int[] selectionSort(int[] V) {
        for (int i = 0; i < V.length - 1; i++) {
            printArray(V);
            int min = i;
            for (int j = i + 1; j < V.length; j++) { // ✅ fixed condition
                if (V[min] > V[j]) {
                    min = j;
                }
            }
            int aux = V[i];
            V[i] = V[min];
            V[min] = aux;
        }
        return V;
    }

    public static int[] shellShort(int[] V) {
        int step = V.length / 2;
        while (step > 0) {
            System.out.print("k = " + step + " ");
            printArray(V);
            for (int i = step; i < V.length; i++) {
                int j = i - step;
                while (j >= 0) {
                    int k = j + step;
                    if (V[j] > V[k]) {
                        int aux = V[j];
                        V[j] = V[k];
                        V[k] = aux;
                    } else {
                        j = -1;
                    }
                    j = -step;
                }
            }
            step = step / 2;
        }
        return V;
    }

    /**
     * Sorts a non-negative integer array using LSD Radix Sort (base 10).
     * <p>
     * This implementation performs a stable counting sort for each digit, from
     * least significant digit to most significant digit. It does not require
     * all numbers to have the same number of digits; the number of passes is
     * determined by the maximum value in the array.
     * </p>
     *
     * @param V the array of non-negative integers to sort (may be modified)
     * @return a reference to the sorted array (the same array instance is not
     * mutated in-place; a new array with sorted elements is returned)
     * @throws IllegalArgumentException if the array contains negative numbers
     */
    public static int[] radixSort(int[] V) {
        if (V == null || V.length <= 1) {
            return V;
        }
        for (int i : V) {
            if (i < 0) {
                throw new IllegalArgumentException("radixSort only supports non-negative integers.");
            }
        }
        int max = Arrays.stream(V).max().orElse(0);
        int maxDigits = Integer.toString(max).length();
        int place = 1;
        for (int d = 0; d <= maxDigits; d++) {
            printArray(V);
            V = countingSortByDigit(V, place);
            place *= 10;
        }
        return V;
    }

    /**
     * Implements the Merge Sort algorithm for integer arrays.
     * <p>
     * Merge Sort is a divide-and-conquer algorithm that recursively divides the
     * input array into two halves, sorts each half, and merges them into a
     * single sorted array.
     *
     * @param V the array to be sorted
     * @return a new sorted array
     */
    public static int[] mergeSort(int[] V) {
        if (V.length <= 1) {
            return V;
        }

        int n = V.length / 2;
        int[] V1 = new int[n];
        int[] V2 = new int[V.length - n];

        for (int i = 0; i < n; i++) {
            V1[i] = V[i];
        }
        for (int i = 0; i < V.length - n; i++) {
            V2[i] = V[n + i];
        }

        printArray(V);

        printMergeStage(new int[][]{V1, V2});

        V1 = mergeSort(V1);
        V2 = mergeSort(V2);

        printMergeStage(new int[][]{V1, V2});

        V = merge(V1, V2);

        printArray(V);
        return V;
    }

    /**
     * Sorts the given integer array in ascending order using the Heap Sort
     * algorithm.
     *
     * @param V the array to be sorted
     * @return the sorted array in ascending order
     */
    public static int[] heapSort(int[] V) {
        int n = V.length;
        printArray(V);

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(V, n, i);
        }

        printArray(V);

        for (int i = n - 1; i > 0; i--) {
            int temp = V[0];
            V[0] = V[i];
            V[i] = temp;

            heapify(V, i, 0);
            printArray(V);
        }

        return V;
    }

    public static void quickSort(int[] V, int low, int high) {
        printArray(V);
        if (low < high) {
            int piv = partition(V, low, high);
            quickSort(V, low, piv - 1);
            quickSort(V, piv + 1, high);
        }
    }

    /**
     * Checks whether a given integer array is sorted in ascending order.
     *
     * @param V the array to check
     * @return {@code true} if the array is sorted, {@code false} otherwise
     */
    public static boolean isSorted(int[] V) {
        for (int i = 0; i < V.length - 1; i++) {
            if (V[i] > V[i + 1]) {
                System.out.println("Array is not sorted.");
                return false;
            }
        }
        System.out.println("Array is sorted.");
        return true;
    }

    /**
     * Prints the array to the console in a formatted way for visualization.
     *
     * @param V the array to be printed
     */
    private static void printArray(int[] V) {
        System.out.print("[ ");
        for (int i = 0; i < V.length; i++) {
            System.out.print(V[i] + " ");
        }
        System.out.println("]");
    }

    /**
     * Stable counting sort of array by the digit at a given place.
     *
     * @param arr input array of non-negative integers
     * @param place decimal place (1 = units, 10 = tens, ...)
     * @return a new array sorted by the specified digit (stable)
     */
    private static int[] countingSortByDigit(int[] V, int place) {
        int[] count = new int[10];
        for (int value : V) {
            int digit = (value / place) % 10;
            count[digit]++;
        }
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }
        int[] output = new int[V.length];
        for (int i = V.length - 1; i >= 0; i--) {
            int value = V[i];
            int digit = (value / place) % 10;
            int pos = --count[digit];
            output[pos] = value;
        }
        return output;
    }

    /**
     * Merges two sorted arrays into a single sorted array.
     *
     * @param A the first sorted array
     * @param B the second sorted array
     * @return a new merged array in ascending order
     */
    private static int[] merge(int[] A, int[] B) {
        int[] C = new int[A.length + B.length];
        int i = 0, j = 0, k = 0;

        while (i < A.length && j < B.length) {
            if (A[i] <= B[j]) {
                C[k++] = A[i++];
            } else {
                C[k++] = B[j++];
            }
        }

        while (i < A.length) {
            C[k++] = A[i++];
        }
        while (j < B.length) {
            C[k++] = B[j++];
        }

        return C;
    }

    /**
     * Prints the current division or merging stage of Merge Sort.
     * <p>
     * This method visually represents the recursive splitting and merging
     * process by displaying the subarrays at each stage in a single line.
     * <p>
     * Example:
     * <pre>
     * [ 38 27 43 10 ]
     * [ 38 27 ] [ 43 10 ]
     * [ 38 ] [ 27 ] [ 43 ] [ 10 ]
     * [ 27 38 ] [ 10 43 ]
     * [ 10 27 38 43 ]
     * </pre>
     *
     * @param arrays the list of arrays to display in one line
     */
    private static void printMergeStage(int[][] arrays) {
        StringBuilder sb = new StringBuilder();
        for (int[] arr : arrays) {
            sb.append("[ ");
            for (int value : arr) {
                sb.append(value).append(" ");
            }
            sb.append("] ");
        }
        System.out.println(sb.toString().trim());
    }

    /**
     * Ensures the heap property for a subtree rooted at index {@code i}.
     *
     * @param V the array representing the heap
     * @param n the size of the heap
     * @param i the index of the current root node
     */
    private static void heapify(int[] V, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && V[left] > V[largest]) {
            largest = left;
        }

        if (right < n && V[right] > V[largest]) {
            largest = right;
        }

        if (largest != i) {
            int swap = V[i];
            V[i] = V[largest];
            V[largest] = swap;

            heapify(V, n, largest);
        }
    }

    /**
     * Partitions the specified subarray of {@code V} around a pivot element for
     * use in the QuickSort algorithm.
     * <p>
     * This method selects the last element of the subarray {@code V[high]} as
     * the pivot, and rearranges the elements in such a way that all elements
     * less than or equal to the pivot appear before it, and all elements
     * greater than the pivot appear after it.
     * </p>
     *
     * @param V the array of integers to be partitioned
     * @param low the starting index of the subarray to partition (inclusive)
     * @param high the ending index of the subarray to partition (inclusive)
     * @return the index position of the pivot after partitioning
     *
     * <p>
     * <b>Example:</b></p>
     * <pre>
     * int[] arr = {10, 7, 8, 9, 1, 5};
     * int pivotIndex = partition(arr, 0, arr.length - 1);
     * // The array 'arr' is rearranged such that all elements <= pivot are before it,
     * // and all elements > pivot are after it.
     * </pre>
     *
     * @see #quickSort(int[], int, int)
     */
    private static int partition(int[] V, int low, int high) {
        int pivot = V[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (V[j] <= pivot) {
                i++;
                int aux = V[i];
                V[i] = V[j];
                V[j] = aux;
            }
        }
        int aux = V[i + 1];
        V[i + 1] = V[high];
        V[high] = aux;
        return i + 1;
    }
}
