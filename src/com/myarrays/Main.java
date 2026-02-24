/**
 *  Java program to demonstrate sorting array.
 */

package com.myarrays;

import java.util.Arrays;

/**
 *  Main class.
 */
public class Main {

    // Entry point for JVM.
    public static void main(String[] args) {

        // Creating an array of type Client.
        Client[] array = new Client[3];
        array[0] = new Client(20);
        array[1] = new Client(10);
        array[2] = new Client(30);

        Arrays.sort(array);
        System.out.println(array[0].number + " " + array[1].number);
    }
}

// Class Client.
class Client implements Comparable<Client> {

    // Number of a client.
    int number;

    // Constructor of a class Client.
    public Client(int number) {

        this.number = number;

    }

    // Method implementation of interface Comparable.
    @Override
    public int compareTo(Client o) {
        if (this.number > o.number) {
            return 1;
        } else if (this.number < o.number) {
            return -1;
        } else {
            return 0;
        }
    }
}