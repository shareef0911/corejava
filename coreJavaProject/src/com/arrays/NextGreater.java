package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class NextGreater {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Array Size: ");
        int size = sc.nextInt();

        int[] arr = new int[size];
        int[] result = new int[size];

        System.out.println("Enter Array Elements:");

        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < size; i++) {

            result[i] = -1;

            for (int j = 1; j < size; j++) {

                int index = (i + j) % size; // circular traversal

                if (arr[index] > arr[i]) {
                    result[i] = arr[index];
                    break;
                }
            }
        }

        System.out.println(Arrays.toString(result));

        sc.close();
    }
}