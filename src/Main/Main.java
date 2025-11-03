/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import Core.*;

/**
 *
 * @author Rashid
 */
public class Main {

    public static void main(String[] args) {
        int[] V1 = {6, 8, 10, 9, 4, 7, 9, 10};
        Searching.sequentialSearch(V1, 10);

        System.out.println("\n===============================\n");

        int[] V2 = {1, 2, 5, 6, 8, 12, 15, 26, 27, 30, 33, 35, 38, 39, 40};
        Searching.binarySearch(V2, 8);

        System.out.println("\n===============================\n");

        int[] V3 = {1, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59};
        Searching.sequentialSearch(V3, 37);
        Searching.binarySearch(V3, 37);

        System.out.println("\n===============================\n");

        int[] V4_1 = {6, 5, 3, 1, 8, 7, 2, 4};
        Sorting.bubbleSort(V4_1);

        System.out.println("\n===============================\n");

        int[] V4_2 = {6, 5, 3, 1, 8, 7, 2, 4};
        Sorting.insertionSort(V4_2);

        System.out.println("\n===============================\n");

        int[] V4_3 = {6, 5, 3, 1, 8, 7, 2, 4};
        Sorting.selectionSort(V4_3);

        System.out.println("\n===============================\n");

        int[] V5 = {65, 75, 6, 57, 99, 27, 0, 96};
        Sorting.shellShort(V5);

        System.out.println("\n===============================\n");

        int[] V6 = {61, 109, 149, 111, 34, 2, 24, 119, 122, 125, 27, 145};
        Sorting.shellShort(V6);

        System.out.println("\n===============================\n");

        int[] V7 = {325, 418, 128, 56};
        Sorting.radixSort(V7);

        System.out.println("\n===============================\n");

        int[] V8 = {54, 26, 93, 17, 77, 31, 44, 55, 20};
        Sorting.mergeSort(V8);

        System.out.println("\n===============================\n");
        int[] V9 = {15, 60, 8, 16, 44, 27, 12, 35};
        Sorting.heapSort(V9);

        System.out.println("\n===============================\n");
        int[] V10 = {19, 17, 15, 12, 16, 18, 4, 11, 13};
        Sorting.quickSort(V10, 0, V10.length - 1);

        System.out.println("\n===============================\n");

        HashFunctions.moduloFunction(7259, 100);
        HashFunctions.moduloFunction(9359, 100);

        System.out.println("\n===============================\n");

        HashFunctions.quadraticFunction(7259);
        HashFunctions.quadraticFunction(9359);

        System.out.println("\n===============================\n");

        HashFunctions.foldingFunction(7259, true);
        HashFunctions.foldingFunction(9359, true);

        System.out.println("\n===============================\n");

        HashFunctions.truncateFunction(7259);
        HashFunctions.truncateFunction(9359);

        System.out.println("\n===============================\n");

        HashTable table1 = new HashTable(8);
        int[] keys1 = {125, 47, 35, 141, 112};
        table1.addKeys(keys1, 1, 1);

        System.out.println("\n===============================\n");

        HashTable table2 = new HashTable(8);
        table2.addKeys(keys1, 1, 2);

        System.out.println("\n===============================\n");

        HashTable table3 = new HashTable(8);
        table3.addKeys(keys1, 1, 3);

        System.out.println("\n===============================\n");

        NestedArray array = new NestedArray(8);
        array.addKeys(keys1, 1);
        System.out.println(array);

        System.out.println("\n===============================\n");

        array.chaining();

        System.out.println("\n===============================\n");

        int[] keys2 = {54, 26, 93, 17, 77, 31, 44, 55, 20};

        HashTable table4 = new HashTable(11);
        table4.addKeys(keys2, 1, 1);
        System.out.println(table4);

        System.out.println("\n===============================\n");

        HashTable table5 = new HashTable(11);
        table5.addKeys(keys2, 3, 2);
        System.out.println(table5);

        System.out.println("\n===============================\n");

        HashTable table6 = new HashTable(11);
        table6.addKeys(keys2, 4, 2);
        System.out.println(table6);

        System.out.println("\n===============================\n");

        HashTable table7 = new HashTable(11);
        table7.addKeys(keys2, 2, 3);
        System.out.println(table7);

        System.out.println("\n===============================\n");
        NestedArray array2 = new NestedArray(11);
        array2.addKeys(keys2, 5);
        array2.chaining();
    }
}
