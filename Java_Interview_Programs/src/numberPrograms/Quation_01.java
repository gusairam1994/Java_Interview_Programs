package numberPrograms;

import java.util.Scanner;

public class Quation_01 {

	// Print the natural numbers

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Please provide a number : ");
		int number = sc.nextInt();
		
		System.out.print("Natural Numbers are : ");
		for (int i = 1; i <= number; i++) {
			System.out.print(" "+i);
		}
		
		sc.close();

	}

}
