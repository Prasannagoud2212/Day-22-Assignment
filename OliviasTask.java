package com.codegnan.oopexamples;

import java.util.Scanner;

public class OliviasTask {
	    // Recursive method to check if any adjacent pair sums to target
	    public static boolean hasPairSum(int[] arr, int n, int target) {
	        // Base case: if only one or zero elements left, no pair possible
	        if (n <= 1)
	            return false;

	        // Check if the last two elements form the target sum
	        if (arr[n - 1] + arr[n - 2] == target)
	            return true;

	        // Recursive call: check remaining elements
	        return hasPairSum(arr, n - 1, target);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int n = sc.nextInt(); // Array size

	        int[] arr = new int[n];
	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }

	        int target = sc.nextInt(); // Target sum

	        // Call recursive method and print result
	        if (hasPairSum(arr, n, target))
	            System.out.println("found");
	        else
	            System.out.println("not found");

	        sc.close();
	    }
	}


