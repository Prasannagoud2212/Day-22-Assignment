package com.codegnan.oopexamples;

import java.util.Scanner;

public class SumArrayElements {
	    // Recursive method to compute sum of array elements
	    public static int arraySum(int[] arr, int n) {
	        // Base case: if array is empty
	        if (n == 0)
	            return 0;
	        else
	            // Recursive case: add last element + sum of remaining elements
	            return arr[n - 1] + arraySum(arr, n - 1);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int n = sc.nextInt();  // Array size
	        
	        int[] arr = new int[n];
	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }

	        System.out.println(arraySum(arr, n));  // Output total sum
	        sc.close();
	    }
	}


