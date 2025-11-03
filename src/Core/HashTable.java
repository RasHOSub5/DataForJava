/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Core;

import java.util.*;

/**
 * Represents a hash table implemented using an {@code ArrayList<Integer>}
 * structure.
 * <p>
 * This class allows inserting integer keys using a configurable hash function
 * (HF) and a collision resolution strategy (HR). It provides flexible hashing
 * mechanisms such as modulo, quadratic, folding (sum or product), and
 * truncation, along with linear, quadratic, and double hashing for
 * reassignment.
 * <p>
 * The hash table supports collision handling by reassigning keys based on the
 * selected method and prints each step for visualization purposes.
 *
 * @author Rashid
 */
public class HashTable {

    /**
     * The internal ArrayList representing the hash table's storage.
     */
    private ArrayList<Integer> table;

    /**
     * Constructs a new hash table with {@code n} empty positions.
     *
     * @param n the size of the hash table.
     */
    public HashTable(int n) {
        table = new ArrayList<>();
        for (int c = 0; c < n; c++) {
            table.add(null);
        }
    }

    /**
     * Adds a set of integer keys to the hash table using the specified hash
     * function (HF) and hash reassignment method (HR).
     * <p>
     * During insertion, the function prints the current state of the table and
     * the position assigned to each key.
     *
     * @param keys the array of integer keys to be inserted.
     * @param HF the index of the hash function to apply:
     * <ul>
     * <li>1 → Modulo Function</li>
     * <li>2 → Quadratic Function</li>
     * <li>3 → Folding Function (sum)</li>
     * <li>4 → Folding Function (product)</li>
     * <li>5 → Truncation Function</li>
     * </ul>
     * @param HR the index of the hash reassignment method to apply:
     * <ul>
     * <li>1 → Linear Test</li>
     * <li>2 → Quadratic Test</li>
     * <li>3 → Double Hashing (interactive selection)</li>
     * </ul>
     */
    public void addKeys(int[] keys, int HF, int HR) {
        if (HF < 1 || HF > 5 || HR < 1 || HR > 3) {
            System.out.println("HashFuction or HashRassignment invalid index.");
            return;
        }
        for (int key : keys) {
            int pos = H(key, HF, table.size());
            System.out.println("Current element at " + pos + ": " + table.get(pos));
            if (table.get(pos) == null) {
                table.set(pos, key);
            } else {
                int newPos = HR(HR, table, pos, key);
                if (newPos == -1) {
                    System.out.println("Failed to reassign key " + key + " — table may be full. Skipping.");
                    continue;
                }
                table.set(newPos, key);
                pos = newPos;
            }
            System.out.println("FINAL POS: " + pos + ".");
            System.out.println(this + "\n");
        }
    }

    /**
     * Applies the selected hash function to a given key.
     *
     * @param key the key to hash.
     * @param HF the hash function index (1 to 5).
     * @param n the size of the hash table.
     * @return the hash value (position) in the table.
     */
    protected static int H(int key, int HF, int n) {
        int raw;
        if (HF == 1) {
            raw = HashFunctions.moduloFunction(key, n); // this already prints and uses nearest prime
        } else if (HF == 2) {
            raw = HashFunctions.quadraticFunction(key);
        } else if (HF == 3) {
            raw = HashFunctions.foldingFunction(key, true);
        } else if (HF == 4) {
            raw = HashFunctions.foldingFunction(key, false);
        } else if (HF == 5) {
            raw = HashFunctions.truncateFunction(key);
        } else {
            raw = 1;
        }
        if (n <= 0) {
            return 0;
        }
        int pos = Math.floorMod(raw, n);
        return pos;
    }

    /**
     * Handles collisions by reassigning a new position to the key based on the
     * selected hash reassignment method (HR).
     *
     * @param HR the hash reassignment index (1 to 3).
     * @param table the internal hash table.
     * @param pos the current position that caused a collision.
     * @param key the key to reassign.
     * @return the new position for the key.
     */
    private int HR(int HR, ArrayList<Integer> table, int pos, int key) {
        if (HR == 1) {
            System.out.println("Performing Linear Test");
            return HashReassignment.linearTest(table, pos);
        }
        if (HR == 2) {
            System.out.println("Performing Quadratic Test");
            return HashReassignment.quadraticTest(pos, table);
        }
        if (HR == 3) {
            Scanner in = new Scanner(System.in);
            int function;
            int newPos;
            do {
                System.out.println("CLASH FOUND AT POSITION: " + pos + ".");
                System.out.println("1. moduloFunction.");
                System.out.println("2. quadraticFunction.");
                System.out.println("3. foldingFunction with adding.");
                System.out.println("4. foldingFunction with product.");
                System.out.println("5. truncateFunction.");
                System.out.print("Choose a Hash function from 1 to 5: ");
                function = in.nextInt();
                newPos = HashReassignment.doubleHashing(key, function, table);
            } while (newPos == -1);
            return newPos;
        }
        System.out.println("Performing Linear Test BY DEFAULT");
        return 1;
    }

    /**
     * Returns a formatted string representation of the current hash table
     * state.
     * <p>
     * Null positions are shown as empty brackets {@code [  ]}, while occupied
     * positions display their corresponding key.
     *
     * @return a string representing the table’s structure.
     */
    @Override
    public String toString() {
        StringBuilder stringTable = new StringBuilder();
        stringTable.append("[ ");
        for (int pos = 0; pos < table.size(); pos++) {
            if (table.get(pos) == null) {
                stringTable.append("[  ]");
            } else {
                stringTable.append("[ " + table.get(pos) + " ]");
            }
        }
        stringTable.append(" ]");
        return stringTable.toString();
    }

}
