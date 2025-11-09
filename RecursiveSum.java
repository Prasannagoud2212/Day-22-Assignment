package com.codegnan.oopexamples;

import java.util.Scanner;

public class RecursiveSum {
	    // Recursive method to compute sum of first n natural numbers
	    public static int sum(int n) {
	        // Base case
	        if (n == 0)
	            return 0;
	        else
	            // Recursive case: sum(n) = n + sum(n-1)
	            return n + sum(n - 1);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int n = sc.nextInt();  // Input number of terms
	        System.out.println(sum(n));  // Output the sum
	        sc.close();
	    }
	}


