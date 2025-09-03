package numberPrograms;

import java.util.Scanner;

public class Quation_08 {

	// Count the number of digits in a number

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Please provide a number : ");
		int number = sc.nextInt();
		int count = 0;

		while (number != 0) {
			number = number / 10; // remove last digit
			count++;
		}

		System.out.println("Number of digits: " + count);

		sc.close();

	}

}
