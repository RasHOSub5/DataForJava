/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Core;

import java.util.ArrayList;

/**
 * The {@code HashReassignment} class provides static methods for resolving
 * collisions in open-addressing hash tables through various probing strategies.
 * <p>
 * This utility class implements three of the most common techniques for
 * reassigning keys when a collision occurs: <b>linear probing</b>,
 * <b>quadratic probing</b>, and <b>double hashing</b>. Each method searches for
 * the next available slot in a hash table represented as an
 * {@link ArrayList}{@code <Integer>}.
 * </p>
 *
 * <h2>Implemented Collision-Resolution Strategies</h2>
 * <ul>
 * <li><b>Linear Probing:</b> {@link #linearTest(ArrayList, int)} — scans
 * sequentially for the next available slot.</li>
 * <li><b>Quadratic Probing:</b> {@link #quadraticTest(int, ArrayList)} — checks
 * positions at quadratic intervals from the initial hash index.</li>
 * <li><b>Double Hashing:</b> {@link #doubleHashing(int, int, ArrayList)} — uses
 * a secondary hash function to calculate probe intervals.</li>
 * </ul>
 *
 * <p>
 * The class is designed for use within educational or experimental
 * implementations of hash tables, allowing comparison between different
 * collision-handling techniques.
 * </p>
 *
 * <p>
 * This class cannot be instantiated, as all its methods are declared
 * {@code static}.
 * </p>
 *
 * @author Rashid
 */
public class HashReassignment {

    /**
     * Performs linear probing to find the first available position in the hash
     * table.
     * <p>
     * This method sequentially scans the table from the clash position and
     * returns the index of the first {@code null} slot found.
     * </p>
     *
     * @param table the hash table represented as an {@link ArrayList} of
     * {@link Integer}
     * @param startPos the position where the clash happens
     * @return the index of the first available slot, or {@code -1} if the table
     * is full
     */
    protected static int linearTest(ArrayList<Integer> table, int startPos) {
        int m = table.size();
        for (int i = 0; i < m; i++) {
            int idx = (startPos + i + 1) % m;
            if (table.get(idx) == null) {
                return idx;
            }
        }
        return -1;
    }

    /**
     * Performs quadratic probing to find an available position in the hash
     * table.
     * <p>
     * Starting from the given base position {@code pos}, this method checks
     * successive positions by adding {@code i²} until an empty slot is found or
     * the table boundary is reached.
     * </p>
     *
     * @param pos the initial position (base hash index)
     * @param table the hash table represented as an {@link ArrayList} of
     * {@link Integer}
     * @return the index of the first available slot found using quadratic
     * probing, or {@code -1} if no available slot exists
     */
    protected static int quadraticTest(int pos, ArrayList<Integer> table) {
        int m = table.size();

        for (int i = 1; i < m; i++) {
            int offset = i * i;
            int newPos = (pos + offset) % m;
            System.out.println("Currently checking position: " + newPos);
            if (table.get(newPos) == null) {
                return newPos;
            }
        }
        return -1;
    }

    /**
     * Performs double hashing collision resolution using a secondary hash
     * function.
     *
     * @param key the key that caused the collision
     * @param NF the secondary hash function number (1–5)
     * @param table the hash table where to search for a free slot
     * @return the new position found, or -1 if no valid position was found
     */
    protected static int doubleHashing(int key, int NF, ArrayList<Integer> table) {
        int m = table.size();
        int i = 0;
        int newPos;

        int h1 = HashTable.H(key, 1, m);
        int h2 = HashTable.H(key, NF, m);

        if (h2 == 0) {
            h2 = 1;
        }
        while (i < m) {
            newPos = (h1 + i * h2) % m;
            System.out.println("Attempt " + i + ": checking position " + newPos + ".");
            if (table.get(newPos) == null) {
                return newPos;
            }
            i++;
        }

        System.out.println("Failed to find a new position using this hash function.");
        return -1;
    }

}
