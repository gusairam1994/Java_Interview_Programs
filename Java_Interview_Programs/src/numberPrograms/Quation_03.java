package numberPrograms;

import java.util.Scanner;

public class Quation_03 {

	// Print the odd numbers

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Please provide a number : ");
		int number = sc.nextInt();
		
		System.out.print("Odd Numbers are : ");
		for (int i = 1; i <= number; i++) {
			if (i % 2 != 0) {
				System.out.print(" " + i);
			}
		}

		sc.close();

	}

}
