package numberPrograms;

import java.util.Scanner;

public class Quation_09 {

	// Find the given number is Palindrome or not 

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Please provide a number : ");
		int number = sc.nextInt();
		int origionalNumber=number;
		int reverseNumber = 0;
		
		while(number !=0) {
			reverseNumber=reverseNumber*10+number%10;
			number=number/10;
		}
		
		if(origionalNumber==reverseNumber) {
			System.out.println("Given number "+origionalNumber+" is Palindrome number ");
		}else {
			System.out.println("Given number "+origionalNumber+" is not a Palindrome number ");
		}
		

		

		sc.close();

	}

}
