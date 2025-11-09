package com.codegnan.oopexamples;

import java.util.Scanner;

public class PowersForAlgebraClass {
	    // Recursive method to calculate x^n
	    public static long power(int x, int n) {
	        // Base case: any number raised to 0 is 1
	        if (n == 0)
	            return 1;
	        else
	            // Recursive case: x^n = x * x^(n-1)
	            return x * power(x, n - 1);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int x = sc.nextInt();  // Base
	        int n = sc.nextInt();  // Exponent

	        System.out.println(power(x, n));  // Output x^n
	        sc.close();
	    }
	}


