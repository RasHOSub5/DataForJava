/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Core;

import static Core.HashTable.H;
import java.util.*;

/**
 * The {@code NestedArray} class represents a two-dimensional dynamic array
 * structure used to simulate a hash table with vertical chaining.
 * <p>
 * Each column of the nested array corresponds to a hash address, and each
 * subsequent row represents an additional level of collision for that address.
 * When a collision occurs, the conflicting key is placed in a new layer
 * (ArrayList) at the same column index. This allows visualization and
 * management of collisions in a vertical manner.
 * </p>
 *
 * <h2>Conceptual Overview</h2>
 * <ul>
 * <li>The first internal array (index 0) stores the address indices
 * {@code [0, 1, 2, ..., n-1]}.</li>
 * <li>Each additional array represents one "layer" of inserted keys.</li>
 * <li>When a collision occurs at position {@code pos}, a new null-layer is
 * added and the key is placed in that layer’s {@code pos} slot.</li>
 * </ul>
 *
 * <p>
 * The class provides methods to insert keys using a given hash function
 * (referenced from {@link HashTable#H(int, int, int)}), visualize the chained
 * structure with arrows, and produce a formatted string representation of the
 * table contents.
 * </p>
 *
 * <p>
 * This structure is primarily designed for educational and demonstrative
 * purposes, illustrating how collisions can be visualized and managed within
 * open addressing or chaining contexts.
 * </p>
 *
 * @author Rashid
 */
public class NestedArray {

    private ArrayList<ArrayList<Integer>> Arrays;

    /**
     * Constructs a {@code NestedArray} with the specified number of columns.
     * <p>
     * Initializes the first internal list with the sequence of indices
     * {@code [0, 1, ..., n - 1]} and creates one empty (null-filled) array for
     * data insertion.
     * </p>
     *
     * @param n the number of addressable positions in the hash table
     */
    public NestedArray(int n) {
        this.Arrays = new ArrayList<ArrayList<Integer>>();
        ArrayList<Integer> index = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            index.add(i);
        }
        Arrays.add(index);
        addNullArray();
    }

    /**
     * Inserts multiple keys into the nested array using a specified hash
     * function.
     * <p>
     * For each key, its hash address is computed via
     * {@link HashTable#H(int, int, int)}. If the target position is available
     * ({@code null}), the key is placed there. Otherwise, a new null-filled
     * array is created to represent a collision layer, and the key is stored at
     * the same column index in that layer.
     * </p>
     *
     * @param keys the set of integer keys to insert
     * @param HF the hash function index (1–5) to be used
     */
    public void addKeys(int[] keys, int HF) {
        if (HF < 1 || HF > 5) {
            System.out.println("Invalid HasFucntion index.");
            return;
        }
        for (int key : keys) {
            int pos = H(key, HF, Arrays.get(0).size());
            if (Arrays.get(1).get(pos) == null) {
                Arrays.get(1).set(pos, key);
            } else {
                addNullArray();
                Arrays.get(Arrays.size() - 1).set(pos, key);
            }
        }
    }

    /**
     * Adds a new null-filled internal array (collision layer) to the nested
     * array structure.
     * <p>
     * This layer is created when a collision occurs and provides additional
     * storage slots corresponding to each address position in the hash table.
     * </p>
     */
    private void addNullArray() {
        ArrayList<Integer> nullArray = new ArrayList<>();
        for (int i = 0; i < Arrays.get(0).size(); i++) {
            nullArray.add(null);
        }
        Arrays.add(nullArray);
    }

    /**
     * Prints the hash table structure in a vertical chaining format, showing
     * each collision as a downward link (⬇).
     */
    public void chaining() {
        int rows = Arrays.size();
        int cols = Arrays.get(0).size();
        for (int i = 0; i < cols; i++) {
            System.out.printf("[  ] ");
        }
        System.out.println();
        for (int j = 1; j < rows; j++) {
            for (int i = 0; i < cols; i++) {
                if (Arrays.get(j).get(i) != null) {
                    System.out.print("  ⬇  ");
                } else {
                    System.out.print("     ");
                }
            }
            System.out.println();
            for (int i = 0; i < cols; i++) {
                Integer value = Arrays.get(j).get(i);
                if (value != null) {
                    System.out.printf("[%d] ", value);
                } else {
                    System.out.print("     ");
                }
            }
            System.out.println();
        }
    }

    /**
     * Returns a formatted string representation of the nested array, displaying
     * all collision layers vertically per column.
     * <p>
     * Empty positions are represented as {@code [ ]}, while occupied positions
     * display their corresponding key values.
     * </p>
     *
     * @return a string visualization of the nested array
     */
    @Override
    public String toString() {
        StringBuilder string = new StringBuilder();

        for (int j = 0; j < Arrays.get(0).size(); j++) {
            for (int i = 0; i < Arrays.size(); i++) {
                if (Arrays.get(i).get(j) == null) {
                    string.append("[ ]");
                } else {
                    string.append("[ " + Arrays.get(i).get(j) + " ]");
                }
            }
            string.append("\n");
        }
        return string.toString();
    }

}
