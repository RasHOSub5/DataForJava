/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Core;

/**
 * The {@code Searching} class provides static implementations of fundamental
 * searching algorithms for integer arrays, including sequential (linear) and
 * binary search.
 *
 * @author Rashid
 */
public class Searching {

    /**
     * Performs a sequential (linear) search for a given element in an array.
     *
     * @param V the array to be searched
     * @param data the element to look for
     * @return {@code true} if the element is found, {@code false} otherwise
     */
    public static boolean sequentialSearch(int[] V, int data) {
        for (int i = 0; i < V.length; i++) {
            printArray(V, i);
            if (V[i] == data) {
                System.out.println("Element: " + V[i] + " found at position: " + (i + 1) + ".");
                return true;
            }
        }
        System.out.println("Element: " + data + " not found.");
        return false;
    }

    /**
     * Performs a binary search on a sorted array.
     * <p>
     * If the array is not sorted in ascending order, the search is not
     * performed.
     * </p>
     *
     * @param V the sorted array to be searched
     * @param data the element to look for
     * @return {@code true} if the element is found, {@code false} otherwise
     */
    public static boolean binarySearch(int[] V, int data) {
        if (!Sorting.isSorted(V)) {
            System.out.println("Can't use binary search on an unsorted array.");
            return false;
        }
        int steps = 1;
        int inf = 0;
        int sup = V.length - 1;
        while (inf <= sup) {
            int half = (inf + sup) / 2;
            printArray(V, half);
            if (data == V[half]) {
                System.out.println("Element: " + data + " found at position: " + (half + 1) + " in " + steps + " steps.");
                return true;
            } else if (data > V[half]) {
                inf = half + 1;
                steps++;
            } else {
                sup = half - 1;
                steps++;
            }
        }
        System.out.println("Element: " + data + " not found.");
        return false;
    }

    /**
     * Prints the array visually highlighting the current position. The current
     * element is enclosed in brackets [ ] to indicate the current index during
     * iteration.
     *
     *
     * @param V the array to be printed
     * @param pos the current index to highlight
     */
    private static void printArray(int[] V, int pos) {
        System.out.print("[ ");
        for (int i = 0; i < V.length; i++) {
            if (i == pos) {
                System.out.print("[ " + V[i] + " ] ");
            } else {
                System.out.print(V[i] + " ");
            }
        }
        System.out.println("]");
    }

}
