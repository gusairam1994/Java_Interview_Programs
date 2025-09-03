package numberPrograms;

import java.util.Scanner;

public class Quation_06 {

	// Reverse a number using operations

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Please provide a number : ");
		int number = sc.nextInt();
		int revNumber = 0;

		while (number != 0) {

			revNumber = revNumber * 10 + number % 10; 
			number = number / 10;  
		}
		
//	Suppose number = 123 and revNumber = 0 initially:
//			Iteration 1
//	revNumber = 0 * 10 + 123 % 10 = 0 + 3 = 3
//			number = 123 / 10 = 12
//	Iteration 2
//			revNumber = 3 * 10 + 12 % 10 = 30 + 2 = 32
//			number = 12 / 10 = 1
//	Iteration 3
//			revNumber = 32 * 10 + 1 % 10 = 320 + 1 = 321
//			number = 1 / 10 = 0 → loop stops
//			Final result: revNumber = 321, which is the reverse of 123.

		System.out.println("Reverse number is : "+revNumber);
		
		// Reverse a number using StringBuilder
		/*
		 * StringBuilder sb=new StringBuilder(); sb.append(number); StringBuilder
		 * revNumber=sb.reverse(); System.out.println(revNumber);
		 * 
		 * 
		 * // Reverse a number using StringBuffer StringBuffer sb=new StringBuffer();
		 * sb.append(number); StringBuffer revNumber=sb.reverse();
		 * System.out.println(revNumber);
		 */
		sc.close();

	}

}
