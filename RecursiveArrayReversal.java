package com.codegnan.oopexamples;

import java.util.Scanner;

public class RecursiveArrayReversal {
	    // Recursive method to reverse the array
	    public static void reverseArray(int[] arr, int start, int end) {
	        // Base case: stop when start >= end
	        if (start >= end)
	            return;

	        // Swap elements at start and end
	        int temp = arr[start];
	        arr[start] = arr[end];
	        arr[end] = temp;

	        // Recursive call moving inward
	        reverseArray(arr, start + 1, end - 1);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int n = sc.nextInt();  // Array size

	        int[] arr = new int[n];
	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }

	        // Reverse the array using recursion
	        reverseArray(arr, 0, n - 1);

	        // Print reversed array
	        for (int i = 0; i < n; i++) {
	            System.out.print(arr[i] + (i < n - 1 ? " " : ""));
	        }

	        sc.close();
	    }
	}


