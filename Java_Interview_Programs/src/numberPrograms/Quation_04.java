package numberPrograms;

import java.util.Scanner;

public class Quation_04 {

	// Print the prime numbers

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Please provide a number : ");
		int number = sc.nextInt();

		System.out.print("Prime Numbers are : ");
	
		for (int n = 2; n <= number; n++) {
			int count = 0;

			// Check if 'n' is prime
			for (int i = 1; i <= n; i++) {
				if (n % i == 0) {
					count++;
				}
			}

			if (count == 2) { // Prime number condition
				System.out.print(n + " ");
			}
		}

		sc.close();

	}

}
