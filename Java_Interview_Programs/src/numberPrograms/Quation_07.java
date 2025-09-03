package numberPrograms;

import java.util.Scanner;

public class Quation_07 {

	// Total sum of the given number

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Please provide a number : ");
		int number = sc.nextInt();
		int sum = 0;

		while (number != 0) {
			sum = sum + number % 10; // add last digit
			number = number / 10; // remove last digit
		}
		System.out.println("Sum of Digits: " + sum);

		sc.close();

	}

}
