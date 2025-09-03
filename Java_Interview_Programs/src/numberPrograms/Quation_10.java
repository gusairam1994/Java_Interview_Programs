package numberPrograms;

import java.util.Scanner;

public class Quation_10 {

	// Find the factorial of the given number

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Please provide a number : ");
		int number = sc.nextInt();
		int count = 0;

		if (number > 1) {
			for (int i = 1; i <= number; i++) {
				if (number % i == 0) {
					count++;
				}
			}
			if (count == 2) {
				System.out.println("Given number " + number + " is a prime number ");
			} else {
				System.out.println("Given number " + number + " is not a prime number ");
			}
		} else {
			System.out.println("Given number " + number + " is not a prime number ");
		}

		sc.close();

	}

}
